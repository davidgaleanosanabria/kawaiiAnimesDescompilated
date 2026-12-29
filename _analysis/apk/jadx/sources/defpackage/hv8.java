package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hv8 implements mj2 {
    public final Thread D;
    public volatile uw8 E;

    public hv8(Thread thread) {
        this.D = thread;
    }

    @Override // defpackage.mj2
    public final xk2 getContext() {
        return fm3.D;
    }

    @Override // defpackage.mj2
    public final void resumeWith(Object obj) {
        this.E = new uw8(obj);
        LockSupport.unpark(this.D);
    }
}
