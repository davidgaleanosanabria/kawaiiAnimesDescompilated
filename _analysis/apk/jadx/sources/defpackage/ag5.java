package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ag5 extends we6 implements w83, t45 {
    public fg5 G;

    @Override // defpackage.w83
    public final void a() {
        ag5 ag5Var;
        Unsafe unsafe;
        long j;
        fg5 fg5VarK = k();
        while (true) {
            Object objA0 = fg5VarK.a0();
            if (objA0 instanceof ag5) {
                if (objA0 != this) {
                    return;
                }
                wl3 wl3Var = od7.l;
                do {
                    unsafe = tj0.a;
                    j = fg5.E;
                    if (unsafe.compareAndSwapObject(fg5VarK, j, objA0, wl3Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(fg5VarK, j) == objA0);
            } else {
                if (!(objA0 instanceof t45) || ((t45) objA0).b() == null) {
                    return;
                }
                while (true) {
                    Object objG = this.g();
                    if (objG instanceof mt8) {
                        return;
                    }
                    if (objG == this) {
                        return;
                    }
                    objG.getClass();
                    we6 we6Var = (we6) objG;
                    Unsafe unsafe2 = tj0.a;
                    long j2 = we6.F;
                    mt8 mt8Var = (mt8) unsafe2.getObjectVolatile(we6Var, j2);
                    if (mt8Var == null) {
                        mt8Var = new mt8(we6Var);
                        unsafe2.putObjectVolatile(we6Var, j2, mt8Var);
                    }
                    mt8 mt8Var2 = mt8Var;
                    while (true) {
                        Unsafe unsafe3 = tj0.a;
                        long j3 = we6.D;
                        ag5Var = this;
                        if (unsafe3.compareAndSwapObject(ag5Var, j3, objG, mt8Var2)) {
                            we6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(ag5Var, j3) != objG) {
                            break;
                        } else {
                            this = ag5Var;
                        }
                    }
                    this = ag5Var;
                }
            }
        }
    }

    @Override // defpackage.t45
    public final oc7 b() {
        return null;
    }

    @Override // defpackage.t45
    public final boolean e() {
        return true;
    }

    public final fg5 k() {
        fg5 fg5Var = this.G;
        if (fg5Var != null) {
            return fg5Var;
        }
        vc5.b0("job");
        throw null;
    }

    public boolean l() {
        return true;
    }

    public abstract void n(Throwable th);

    @Override // defpackage.we6
    public final String toString() {
        return getClass().getSimpleName() + '@' + is2.r(this) + "[job@" + is2.r(k()) + s1.END_LIST;
    }
}
