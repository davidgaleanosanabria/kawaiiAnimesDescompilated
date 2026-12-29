package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qma extends ag5 {
    public static final /* synthetic */ long J = tj0.a.objectFieldOffset(qma.class.getDeclaredField("_state$volatile"));
    public final Thread H = Thread.currentThread();
    public w83 I;
    private volatile /* synthetic */ int _state$volatile;

    public static void p(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // defpackage.ag5
    public final boolean l() {
        return true;
    }

    @Override // defpackage.ag5
    public final void n(Throwable th) {
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = J;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                p(intVolatile);
                throw null;
            }
            qma qmaVar = this;
            if (unsafe.compareAndSwapInt(qmaVar, J, intVolatile, 2)) {
                qmaVar.H.interrupt();
                unsafe.putIntVolatile(qmaVar, j, 3);
                return;
            }
            this = qmaVar;
        }
    }

    public final void o() {
        qma qmaVar;
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = J;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                qmaVar = this;
                if (unsafe.compareAndSwapInt(qmaVar, j, intVolatile, 1)) {
                    w83 w83Var = qmaVar.I;
                    if (w83Var != null) {
                        w83Var.a();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        p(intVolatile);
                        throw null;
                    }
                }
                qmaVar = this;
            }
            this = qmaVar;
        }
    }
}
