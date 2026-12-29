package com.unity3d.coherence;

import android.content.Context;
import defpackage.fi3;
import defpackage.w57;
import defpackage.y47;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
final class CoherenceBridge {
    static {
        System.loadLibrary("unitycoherencenative");
        g.a = new fi3((byte) 27);
        protectFromReflection(new Class[]{g.class, Coherence.class, CoherenceBridge.class, y47.class, e.class, w57.class});
    }

    private CoherenceBridge() {
    }

    public static native byte[] getCommonAttributes(long j, int i, int i2);

    public static native byte[] getVersions(long j);

    public static native long init(Coherence coherence, Context context, String str, int i);

    public static native boolean isInitialized(long j);

    public static native void postPlatformEvent(long j, int i, int i2, String str);

    public static native void protectFromReflection(Class<?>[] clsArr);

    public static native boolean reflectionDenied(Class<?> cls, String str);

    public static native void setExternalUserId(long j, String str);

    public static native void setLogHandler(LogHandler logHandler);

    public static native long vmCreate(long j, byte[] bArr);

    public static native void vmDrop(long j, long j2);

    public static native VmInvokeResult vmInvokeMain(long j, long j2, byte[] bArr);

    public static native String vmLastError(long j);

    public static native void warmPlugins(long j);
}
