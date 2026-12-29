package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gc5 extends AbstractOwnableSynchronizer implements Runnable {
    public final pxa D;

    public gc5(pxa pxaVar) {
        this.D = pxaVar;
    }

    public static void a(gc5 gc5Var, Thread thread) {
        gc5Var.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.D.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
