package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class zf5 extends fg5 implements x62 {
    public final boolean F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf5(xf5 xf5Var) {
        super(true);
        boolean z = true;
        d0(xf5Var);
        Unsafe unsafe = tj0.a;
        long j = fg5.D;
        bs1 bs1Var = (bs1) unsafe.getObjectVolatile(this, j);
        cs1 cs1Var = bs1Var instanceof cs1 ? (cs1) bs1Var : null;
        if (cs1Var == null) {
            z = false;
            break;
        }
        fg5 fg5VarK = cs1Var.k();
        while (!fg5VarK.X()) {
            bs1 bs1Var2 = (bs1) tj0.a.getObjectVolatile(fg5VarK, j);
            cs1 cs1Var2 = bs1Var2 instanceof cs1 ? (cs1) bs1Var2 : null;
            if (cs1Var2 == null) {
                z = false;
                break;
            }
            fg5VarK = cs1Var2.k();
        }
        this.F = z;
    }

    @Override // defpackage.fg5
    public final boolean X() {
        return this.F;
    }

    @Override // defpackage.fg5
    public final boolean Y() {
        return true;
    }

    public final boolean t0() {
        return g0(oab.a);
    }

    public final boolean u0(Throwable th) {
        return g0(new a72(false, th));
    }
}
