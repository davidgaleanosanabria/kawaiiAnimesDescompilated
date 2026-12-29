package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ib6 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ AtomicBoolean E;

    public /* synthetic */ ib6(AtomicBoolean atomicBoolean, byte b) {
        this.D = b;
        this.E = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        AtomicBoolean atomicBoolean = this.E;
        switch (b) {
            case 0:
                atomicBoolean.set(true);
                break;
            default:
                atomicBoolean.set(true);
                break;
        }
    }
}
