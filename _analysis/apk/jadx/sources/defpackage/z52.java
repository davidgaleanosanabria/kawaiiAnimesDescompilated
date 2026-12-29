package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class z52 {
    public final ur a;
    public final AtomicReference b;

    public z52(ur urVar) {
        urVar.getClass();
        this.a = urVar;
        this.b = new AtomicReference(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(oj2 oj2Var) {
        y52 y52Var;
        if (oj2Var instanceof y52) {
            y52Var = (y52) oj2Var;
            int i = y52Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                y52Var.F = i - Integer.MIN_VALUE;
            } else {
                y52Var = new y52(this, oj2Var);
            }
        } else {
            y52Var = new y52(this, oj2Var);
        }
        Object objB = y52Var.D;
        int i2 = y52Var.F;
        if (i2 == 0) {
            jy0.F(objB);
            y52Var.F = 1;
            objB = this.a.b(y52Var);
            il2 il2Var = il2.D;
            if (objB == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(objB);
        }
        this.b.set((s65) objB);
        return objB;
    }
}
