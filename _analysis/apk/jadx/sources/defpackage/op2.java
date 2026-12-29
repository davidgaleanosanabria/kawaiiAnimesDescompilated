package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class op2 {
    public final boolean a;
    public final AtomicReference b = new AtomicReference(null);
    public final op7 c = new op7(0.0f);

    public op2(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(oj2 oj2Var) {
        np2 np2Var;
        if (oj2Var instanceof np2) {
            np2Var = (np2) oj2Var;
            int i = np2Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                np2Var.F = i - Integer.MIN_VALUE;
            } else {
                np2Var = new np2(this, oj2Var);
            }
        } else {
            np2Var = new np2(this, oj2Var);
        }
        Object obj = np2Var.D;
        int i2 = np2Var.F;
        mj2 mj2Var = null;
        if (i2 == 0) {
            jy0.F(obj);
            qb qbVar = new qb(this, mj2Var, (byte) 16);
            np2Var.F = 1;
            Object objL = t6b.l(qbVar, np2Var);
            il2 il2Var = il2.D;
            if (objL == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        return oab.a;
    }
}
