package com.unity3d.coherence;

import defpackage.y47;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static volatile c d;
    public final d a;
    public final y47 b;
    public final long c;

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:13:0x0051
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public c(android.content.Context r7) {
        /*
            r6 = this;
            r6.<init>()
            java.lang.String r0 = "com.unity3d.coherence.prefs"
            r1 = 0
            android.content.SharedPreferences r0 = r7.getSharedPreferences(r0, r1)
            com.unity3d.coherence.Coherence r2 = new com.unity3d.coherence.Coherence
            r2.<init>(r7, r0)
            java.lang.String r0 = "0.3.0"
            r3 = 2
            long r2 = com.unity3d.coherence.CoherenceBridge.init(r2, r7, r0, r3)
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L65
            r6.c = r2
            com.unity3d.coherence.d r0 = new com.unity3d.coherence.d
            r0.<init>(r6)
            r6.a = r0
            y47 r0 = new y47
            r0.<init>(r6, r1)
            r6.b = r0
            android.content.Context r6 = r7.getApplicationContext()     // Catch: java.lang.RuntimeException -> L51
            android.app.Application r6 = (android.app.Application) r6     // Catch: java.lang.RuntimeException -> L51
            q8 r7 = new q8     // Catch: java.lang.RuntimeException -> L51
            r7.<init>(r2, r6)     // Catch: java.lang.RuntimeException -> L51
            android.os.Looper r6 = android.os.Looper.myLooper()     // Catch: java.lang.RuntimeException -> L51
            android.os.Looper r0 = android.os.Looper.getMainLooper()     // Catch: java.lang.RuntimeException -> L51
            if (r6 != r0) goto L45
            r7.run()     // Catch: java.lang.RuntimeException -> L51
            goto L51
        L45:
            android.os.Handler r6 = new android.os.Handler     // Catch: java.lang.RuntimeException -> L51
            android.os.Looper r0 = android.os.Looper.getMainLooper()     // Catch: java.lang.RuntimeException -> L51
            r6.<init>(r0)     // Catch: java.lang.RuntimeException -> L51
            r6.post(r7)     // Catch: java.lang.RuntimeException -> L51
        L51:
            java.lang.Thread r6 = new java.lang.Thread     // Catch: java.lang.Throwable -> L64
            com.unity3d.coherence.b r7 = new com.unity3d.coherence.b     // Catch: java.lang.Throwable -> L64
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "udl-warm"
            r6.<init>(r7, r0)     // Catch: java.lang.Throwable -> L64
            r7 = 1
            r6.setDaemon(r7)     // Catch: java.lang.Throwable -> L64
            r6.start()     // Catch: java.lang.Throwable -> L64
        L64:
            return
        L65:
            java.lang.String r6 = "native initialization returned null (source=2)"
            defpackage.fi3.n(r6)
            r6 = 0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.coherence.c.<init>(android.content.Context):void");
    }
}
