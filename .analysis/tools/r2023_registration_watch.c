#include <jvmti.h>
#include <stdio.h>
#include <string.h>

static const char OWNER[] = "Lme/octo/client/IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII;";
static const char FLAG[] = "lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII";

static void release(jvmtiEnv *env, void *memory) {
    if (memory) (*env)->Deallocate(env, (unsigned char *)memory);
}

static void JNICALL prepare(jvmtiEnv *env, JNIEnv *jni, jthread thread, jclass type) {
    char *signature = NULL;
    if ((*env)->GetClassSignature(env, type, &signature, NULL) != JVMTI_ERROR_NONE) return;
    int match = strcmp(signature, OWNER) == 0;
    release(env, signature);
    if (!match) return;
    jint count = 0;
    jfieldID *fields = NULL;
    if ((*env)->GetClassFields(env, type, &count, &fields) != JVMTI_ERROR_NONE) return;
    for (jint i = 0; i < count; i++) {
        char *name = NULL, *sig = NULL;
        if ((*env)->GetFieldName(env, type, fields[i], &name, &sig, NULL) == JVMTI_ERROR_NONE &&
            !strcmp(name, FLAG) && !strcmp(sig, "Z")) {
            (*env)->SetFieldModificationWatch(env, type, fields[i]);
        }
        release(env, name);
        release(env, sig);
    }
    release(env, fields);
}

static void JNICALL modified(jvmtiEnv *env, JNIEnv *jni, jthread thread, jmethodID method,
                             jlocation location, jclass declaring, jobject instance, jfieldID field,
                             char signature_type, jvalue value) {
    char *name = NULL, *sig = NULL;
    jclass owner = NULL;
    char *type = NULL;
    if (signature_type == 'Z' &&
        (*env)->GetMethodName(env, method, &name, &sig, NULL) == JVMTI_ERROR_NONE &&
        !strcmp(name, "d") && !strcmp(sig, "()V") &&
        (*env)->GetMethodDeclaringClass(env, method, &owner) == JVMTI_ERROR_NONE &&
        (*env)->GetClassSignature(env, owner, &type, NULL) == JVMTI_ERROR_NONE &&
        !strcmp(type, OWNER)) {
        printf("WATCH flag=%s\n", value.z ? "true" : "false");
        fflush(stdout);
    }
    release(env, name);
    release(env, sig);
    release(env, type);
    if (owner) (*jni)->DeleteLocalRef(jni, owner);
}

JNIEXPORT jint JNICALL Agent_OnLoad(JavaVM *vm, char *options, void *reserved) {
    jvmtiEnv *env = NULL;
    if ((*vm)->GetEnv(vm, (void **)&env, JVMTI_VERSION_1_2) != JNI_OK) return JNI_ERR;
    jvmtiCapabilities caps = {0};
    caps.can_generate_field_modification_events = 1;
    if ((*env)->AddCapabilities(env, &caps) != JVMTI_ERROR_NONE) return JNI_ERR;
    jvmtiEventCallbacks callbacks = {0};
    callbacks.ClassPrepare = prepare;
    callbacks.FieldModification = modified;
    if ((*env)->SetEventCallbacks(env, &callbacks, sizeof(callbacks)) != JVMTI_ERROR_NONE) return JNI_ERR;
    if ((*env)->SetEventNotificationMode(env, JVMTI_ENABLE, JVMTI_EVENT_CLASS_PREPARE, NULL) != JVMTI_ERROR_NONE) return JNI_ERR;
    if ((*env)->SetEventNotificationMode(env, JVMTI_ENABLE, JVMTI_EVENT_FIELD_MODIFICATION, NULL) != JVMTI_ERROR_NONE) return JNI_ERR;
    return JNI_OK;
}
