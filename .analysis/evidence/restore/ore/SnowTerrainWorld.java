package fixture;

import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.phys.Vec3;

/** Direct terrain and route checks in a fresh local flat world. No module state writes. */
public final class SnowTerrainWorld implements ClientModInitializer {
    static final BlockPos START=new BlockPos(10,127,68), P=new BlockPos(10,127,71), S=new BlockPos(10,127,77);
    static volatile boolean ready;
    static boolean creating,finished;
    static int ticks,serverTicks,waiting;
    public void onInitializeClient(){
        ServerTickEvents.END_SERVER_TICK.register(SnowTerrainWorld::server);
        ClientTickEvents.END_CLIENT_TICK.register(SnowTerrainWorld::client);
    }
    static void log(String msg){System.out.println("SNOW-WORLD "+msg);}
    static void server(MinecraftServer server){
        if(server.isDedicatedServer()||server.getPlayerList().getPlayers().isEmpty())return;
        int t=++serverTicks;
        if(t!=20&&t!=45)return;
        var src=server.createCommandSourceStack();
        var cmd=server.getCommands();
        if(t==20){cmd.performPrefixedCommand(src,"forceload add 0 62 24 84");return;}
        for(String action:List.of("fill 2 126 63 18 126 83 minecraft:stone",
                "setblock 10 127 71 minecraft:snow[layers=1]",
                "setblock 10 128 71 minecraft:stone",
                "setblock 11 127 71 minecraft:snow[layers=2]",
                "setblock 10 127 77 minecraft:snow[layers=1]",
                "setblock 11 127 77 minecraft:snow[layers=6]",
                "tp @a 10.5 127 68.5"))cmd.performPrefixedCommand(src,action);
        for(int i=1;i<=8;i++)cmd.performPrefixedCommand(src,"setblock "+(4+i)+" 127 80 minecraft:snow[layers="+i+"]");
        ready=true;
        log("sent server blocks");
    }
    static boolean layers(Minecraft c,BlockPos p,int n){
        var state=c.level.getBlockState(p);
        return state.is(Blocks.SNOW)&&state.getValue(SnowLayerBlock.LAYERS)==n;
    }
    static boolean loaded(Minecraft c){
        if(!ready||!START.equals(c.player.blockPosition())||!c.player.onGround())return false;
        if(!layers(c,P,1)||!c.level.getBlockState(P.above()).is(Blocks.STONE)
            ||!layers(c,P.east(),2)||!layers(c,S,1)||!layers(c,S.east(),6))return false;
        for(int i=1;i<=8;i++)if(!layers(c,new BlockPos(4+i,127,80),i))return false;
        return true;
    }
    static void check(boolean ok,String why){if(!ok)throw new AssertionError(why);}
    static void run(Minecraft c){
        var state=c.level.getBlockState(P);
        double shape=state.getShape(c.level,P).bounds().maxY;
        boolean empty=state.getCollisionShape(c.level,P).isEmpty();
        check(shape==.125&&empty,"vanilla shapes");
        log("vanilla outline="+shape+" emptyCollision="+empty);
        var terrain=me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
        for(int i=1;i<=8;i++){
            BlockPos p=new BlockPos(4+i,127,80);
            Vec3 v=terrain.g(p);
            double height=(i-1)*.125;
            check(v.equals(new Vec3(p.getX()+.5,p.getY()+height,p.getZ()+.5))&&terrain.h(p)==height,
                  "layer "+i+" "+v);
        }
        log("centers=8 heights=8");
        var route=me.octo.client.utils.player.pathfinder.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
        for(int i=0;i<2;i++){
            BlockPos result=route.a(P);
            check(P.west().below().equals(result),"nearest "+result);
        }
        log("nearest=9,126,71 repeated=true");
        var pack=me.octo.client.utils.IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
        long[] keys={pack.a(S),pack.a(S.east())};
        var points=me.octo.client.utils.player.pathfinder.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(keys,1.0,4.0,false);
        check(points.size()==2,"steps");
        var first=points.get(0);
        var next=points.get(1);
        check(first.a().equals(S)&&next.a().equals(S.east()),"position");
        check(first.b().y==127.0&&next.b().y==127.625,"height");
        check(first.c().name().equals("WALK")&&next.c().name().equals("JUMP"),"classification");
        log("path=WALK,JUMP delta=0.625");
        log("PASS");
    }
    static void client(Minecraft c){
        if(finished)return;
        if(c.player==null||c.level==null){
            if(!creating&&c.isGameLoadFinished()&&c.getOverlay()==null){
                creating=true;
                var settings=new net.minecraft.world.level.LevelSettings("Snow Fixture",net.minecraft.world.level.GameType.SURVIVAL,
                    net.minecraft.world.level.LevelSettings.DifficultySettings.DEFAULT,true,net.minecraft.world.level.WorldDataConfiguration.DEFAULT);
                c.createWorldOpenFlows().createFreshLevel("Snow Fixture",settings,
                    new net.minecraft.world.level.levelgen.WorldOptions(2499L,false,false),
                    net.minecraft.world.level.levelgen.presets.WorldPresets::createFlatWorldDimensions,c.screen);
            }
            if(++waiting>2400){finished=true;log("FAIL world");c.stop();}
            return;
        }
        if(!c.hasSingleplayerServer())throw new AssertionError("integrated server required");
        if(!loaded(c)){
            if(++ticks>480){finished=true;log("FAIL setup");c.stop();}
            return;
        }
        finished=true;
        try{run(c);}
        catch(Throwable t){log("FAIL "+t.getClass().getName());t.printStackTrace();}
        finally{c.stop();}
    }
}
