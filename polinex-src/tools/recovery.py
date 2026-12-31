"""Query RecoveryIndex output and compare actual bytecode instructions with exact descriptors.

Examples from the module directory (JDK 25, Python 3.10+):
    java tools/RecoveryIndex.java <reference.jar> build/original
    java tools/RecoveryIndex.java build/libs/polinex-1.0.0.jar build/current
    python tools/recovery.py compare build/original build/current build/review
    python tools/recovery.py trace build/original me/octo/client/Polinex i '()Ljava/util/List;' --depth 3
Reflection, possible virtual dispatch implementations and native callees need separate evidence.
"""
from __future__ import annotations

import argparse
from collections import Counter, defaultdict, deque
import csv
import json
from pathlib import Path
import sys
from typing import NamedTuple


class Symbol(NamedTuple):
    owner: str
    name: str
    descriptor: str

    def display(self):
        return self.owner + ("." + self.name + self.descriptor if self.name else "")


def rows(path):
    with path.open("r", encoding="utf-8", newline="") as stream:
        yield from csv.DictReader(stream, delimiter="\t", quoting=csv.QUOTE_NONE)


class Index:
    def __init__(self, path: Path):
        self.folder = path
        self.info, = rows(path / "index.tsv")
        self.symbols = []
        for data in rows(path / "symbols.tsv"):
            if int(data["id"]) != len(self.symbols):
                raise ValueError("Symbol numbering changed")
            self.symbols.append(Symbol(data["owner"], data["name"], data["descriptor"]))
        self.ids = {key: i for i, key in enumerate(self.symbols)}
        if len(self.ids) != len(self.symbols):
            raise ValueError("Duplicate symbol")
        self.members = {}
        self.duplicates = Counter()
        self.flags = defaultdict(list)
        for data in rows(path / "declarations.tsv"):
            key = self.symbols[int(data["id"])]
            self.flags[key].append(data["flags"])
            if key in self.members:
                # Preserve each native declaration's access bits. Duplicate code bodies
                # cannot safely share a call graph node, even if their byte lengths match.
                if data["kind"] != "native" or self.members[key]["kind"] != "native":
                    raise ValueError(f"Conflicting duplicate declarations for {key}")
                self.duplicates[key] += 1
            self.members.setdefault(key, data)
        methods = sum(key.descriptor.startswith("(") for key in self.members)
        if methods + sum(self.duplicates.values()) != int(self.info["methods"]):
            raise ValueError("Method count mismatch")
        self.edges = defaultdict(list)
        self.callers = defaultdict(list)
        totals = Counter()
        with (path / "edges.tsv").open(encoding="utf-8") as stream:
            next(stream)
            for line in stream:
                source, offset, op, target = line.rstrip("\n").split("\t")
                source, target, offset = int(source), int(target), int(offset)
                op = sys.intern(op)
                self.edges[source].append((offset, op, target))
                self.callers[target].append((offset, op, source))
                totals[op] += 1
        for kind, count in (("calls", sum(n for op,n in totals.items() if op.startswith("INVOKE"))),
                            ("field_operations", sum(n for op,n in totals.items() if op.startswith(("GET","PUT")))),
                            ("handles", sum(n for op,n in totals.items() if op.startswith(("LAMBDA_", "ARG_HANDLE_", "LDC_HANDLE_", "BOOTSTRAP_"))))):
            if count != int(self.info[kind]):
                raise ValueError(f"Truncated index for {kind}")
        self.branch_counts = Counter()
        with (path / "branches.tsv").open(encoding="utf-8") as stream:
            next(stream)
            for line in stream:
                self.branch_counts[int(line.partition("\t")[0])] += 1
        self.catch_types = defaultdict(list)
        for item in rows(path / "handlers.tsv"):
            self.catch_types[int(item["source"])].append(item["catch_type"])
        self.annotations = defaultdict(list)
        for item in rows(path / "annotations.tsv"):
            self.annotations[int(item["source"])].append(item["descriptor"])

    def linked(self, key, reverse=False):
        records = self.callers if reverse else self.edges
        for offset, op, target in records.get(self.ids.get(key), ()):
            yield offset, op, self.symbols[target]

    def profile(self, key):
        return Counter((op, target) for _,op,target in self.linked(key))

    def kind(self, key):
        return self.members.get(key, {}).get("kind", "absent")

    def closure(self, keys, reverse=False, depth=1, *, all_edges=False):
        """Return shortest static paths, with every direct call or lambda target kept distinct."""
        distance = {key: 0 for key in keys}
        work = deque(keys)
        while work:
            key = work.popleft()
            if distance[key] == depth:
                continue
            for offset, op, peer in self.linked(key, reverse):
                if not all_edges and not op.startswith(("INVOKE", "LAMBDA_")):
                    continue
                level = distance[key] + 1
                yield level, key, offset, op, peer
                if peer not in distance and peer in self.members:
                    distance[peer] = level
                    work.append(peer)


def writer(stream, *columns):
    table = csv.writer(stream, delimiter="\t", lineterminator="\n", quoting=csv.QUOTE_NONE)
    table.writerow(columns)
    return table.writerow


def compare(original, current, output):
    output.mkdir(exist_ok=False)
    stats = Counter()
    with (output / "members.tsv").open("x", encoding="utf-8", newline="") as members, \
         (output / "changes.tsv").open("x", encoding="utf-8", newline="") as changes:
        member = writer(members, "owner", "name", "descriptor", "original", "current",
                        "original_flags", "current_flags", "original_ops", "current_ops",
                        "original_branches", "current_branches", "original_handlers", "current_handlers",
                        "removed_edges", "added_edges", "review")
        change = writer(changes, "owner", "name", "descriptor", "operation", "target",
                        "member", "type", "original_sites", "current_sites", "original_bci", "current_bci")
        for key in sorted(original.members.keys() | current.members.keys()):
            old, new = original.members.get(key, {}), current.members.get(key, {})
            before, after = original.kind(key), current.kind(key)
            left, right = original.ids.get(key), current.ids.get(key)
            reasons = []
            if before != after:
                reasons.append(before + "->" + after)
            if before == "native":
                stats["native_to_" + after] += 1
            if original.duplicates[key] or current.duplicates[key]:
                reasons.append("duplicate-declaration")
            if old and new and (int(old["flags"]) ^ int(new["flags"])) & 8:
                reasons.append("static-changed")
            if before == after == "code":
                if new["shape"] and new["shape"] != old["shape"]:
                    reasons.append("short:" + new["shape"])
                if original.catch_types.get(left) != current.catch_types.get(right):
                    reasons.append("handler-types")
            if sorted(original.annotations.get(left, ())) != sorted(current.annotations.get(right, ())):
                reasons.append("annotations")
            a, b = original.profile(key), current.profile(key)
            removed, added = a-b, b-a
            if removed or added:
                stats["changed_edge_sets"] += 1
                if any(target.owner == "me/octo/client/PXDyn" for _, target in added):
                    reasons.append("dynamic-placeholder")
                if any(op.startswith("LAMBDA_") for op,_ in removed.keys() | added.keys()):
                    reasons.append("lambda-targets")
                for op, target in sorted(removed.keys() | added.keys()):
                    def sites(index):
                        return ",".join(str(bci) for bci, instruction, peer in index.linked(key)
                                        if op == instruction and target == peer)
                    change((*key, op, *target, a[op,target], b[op,target], sites(original), sites(current)))
            if before == "code" and after == "absent":
                stats["missing_original_code"] += 1
            if key.descriptor.startswith("(") and before != "absent":
                stats["original_method_keys"] += 1
            member((*key, before, after, ",".join(original.flags.get(key, ())), ",".join(current.flags.get(key, ())),
                    old.get("instructions",""), new.get("instructions",""),
                    original.branch_counts[left], current.branch_counts[right],
                    old.get("handlers",""), new.get("handlers",""), sum(removed.values()), sum(added.values()),
                    "|".join(reasons)))
    report = dict(original=original.info, current=current.info, counts=dict(stats),
                  scope="Static declarations and bytecode operations. Site counts do not establish equal behavior.")
    (output / "summary.json").write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(json.dumps(report["counts"], sort_keys=True))


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    commands = parser.add_subparsers(dest="mode", required=True)
    pair = commands.add_parser("compare")
    for name in ("original","current","output"):
        pair.add_argument(name,type=Path)
    trace = commands.add_parser("trace")
    trace.add_argument("index",type=Path)
    trace.add_argument("owner",help="JVM internal owner or fully qualified binary name")
    trace.add_argument("name",nargs="?")
    trace.add_argument("descriptor",nargs="?")
    trace.add_argument("--reverse",action="store_true")
    trace.add_argument("--all-edges",action="store_true", help="Include field, allocation, type and metadata edges")
    trace.add_argument("--depth",default=1,type=int)
    args = parser.parse_args()
    if args.mode == "compare":
        compare(Index(args.original),Index(args.current),args.output)
    else:
        if (args.name is None) != (args.descriptor is None) or args.depth < 1:
            parser.error("Specify both member and descriptor, or neither. Depth must be positive.")
        index = Index(args.index)
        roots = [key for key in index.symbols if key.owner == args.owner.replace(".","/")
                 and (args.name is None or (key.name,key.descriptor) == (args.name,args.descriptor))]
        if not roots:
            parser.error("Symbol not found")
        out = writer(sys.stdout, "depth","caller","bci","operation","target")
        for level, source, offset, op, dest in index.closure(roots,args.reverse,args.depth,all_edges=args.all_edges):
            if args.reverse:
                source, dest = dest, source
            out((level,source.display(),offset,op,dest.display()))


if __name__ == "__main__":
    main()
