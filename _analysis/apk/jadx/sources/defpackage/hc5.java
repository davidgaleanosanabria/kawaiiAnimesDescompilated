package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hc5 extends AbstractOwnableSynchronizer implements Runnable {
    public final oxa D;

    public hc5(oxa oxaVar) {
        this.D = oxaVar;
    }

    public final void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.D.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
