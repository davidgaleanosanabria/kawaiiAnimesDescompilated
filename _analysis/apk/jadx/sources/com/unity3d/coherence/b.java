package com.unity3d.coherence;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {
    public final /* synthetic */ long D;

    public b(long j) {
        this.D = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            CoherenceBridge.warmPlugins(this.D);
        } catch (Throwable unused) {
        }
    }
}
