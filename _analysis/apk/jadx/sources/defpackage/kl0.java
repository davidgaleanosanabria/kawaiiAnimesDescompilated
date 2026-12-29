package defpackage;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kl0 implements r8a {
    public final /* synthetic */ byte D;
    public final /* synthetic */ int E;

    public /* synthetic */ kl0(int i, byte b) {
        this.D = b;
        this.E = i;
    }

    @Override // defpackage.r8a
    public final Object get() {
        byte b = this.D;
        int i = this.E;
        switch (b) {
            case 0:
                return new HandlerThread(ml0.a(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(ml0.a(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
