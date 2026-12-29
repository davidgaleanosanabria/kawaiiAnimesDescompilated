package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zk2 extends o0 implements pj2 {
    public static final yk2 Key = new yk2(beb.E, new jf2((byte) 11));

    public zk2() {
        super(beb.E);
    }

    public static /* synthetic */ zk2 limitedParallelism$default(zk2 zk2Var, int i, String str, int i2, Object obj) {
        if (obj != null) {
            rj6.u("Super calls with default arguments not supported in this target, function: limitedParallelism");
            return null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return zk2Var.limitedParallelism(i, str);
    }

    public void dispatch(xk2 xk2Var, Runnable runnable) {
        xv2.E.dispatch(xk2Var, runnable);
    }

    public void dispatchYield(xk2 xk2Var, Runnable runnable) {
        c6c.M(this, xk2Var, runnable);
    }

    @Override // defpackage.o0, defpackage.xk2
    public /* bridge */ <E extends vk2> E get(wk2 wk2Var) {
        return (E) sb7.v(this, wk2Var);
    }

    @Override // defpackage.pj2
    public final <T> mj2 interceptContinuation(mj2 mj2Var) {
        return new k73(this, mj2Var);
    }

    public boolean isDispatchNeeded(xk2 xk2Var) {
        return !(this instanceof dab);
    }

    public zk2 limitedParallelism(int i, String str) {
        qh0.k(i);
        return new s96(this, i, str);
    }

    @Override // defpackage.o0, defpackage.xk2
    public /* bridge */ xk2 minusKey(wk2 wk2Var) {
        return sb7.H(this, wk2Var);
    }

    @Override // defpackage.pj2
    public final void releaseInterceptedContinuation(mj2 mj2Var) {
        Unsafe unsafe;
        long j;
        mj2Var.getClass();
        k73 k73Var = (k73) mj2Var;
        do {
            unsafe = tj0.a;
            j = k73.K;
        } while (unsafe.getObjectVolatile(k73Var, j) == c6c.b);
        Object objectVolatile = unsafe.getObjectVolatile(k73Var, j);
        rj1 rj1Var = objectVolatile instanceof rj1 ? (rj1) objectVolatile : null;
        if (rj1Var != null) {
            rj1Var.p();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + is2.r(this);
    }

    @z03
    public /* synthetic */ zk2 limitedParallelism(int i) {
        return limitedParallelism(i, null);
    }

    @z03
    public final zk2 plus(zk2 zk2Var) {
        return zk2Var;
    }
}
