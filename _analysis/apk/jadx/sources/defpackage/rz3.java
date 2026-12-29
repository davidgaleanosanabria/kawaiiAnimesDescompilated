package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class rz3 {
    public static final rz3 a = new rz3();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(t54 t54Var, oj2 oj2Var) {
        qz3 qz3Var;
        if (oj2Var instanceof qz3) {
            qz3Var = (qz3) oj2Var;
            int i = qz3Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                qz3Var.F = i - Integer.MIN_VALUE;
            } else {
                qz3Var = new qz3(this, oj2Var);
            }
        } else {
            qz3Var = new qz3(this, oj2Var);
        }
        Object objY = qz3Var.D;
        int i2 = qz3Var.F;
        if (i2 == 0) {
            jy0.F(objY);
            qz3Var.F = 1;
            objY = pm6.y(t54Var, qz3Var);
            il2 il2Var = il2.D;
            if (objY == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(objY);
        }
        wz3 wz3Var = (wz3) objY;
        if (wz3Var == null || !(wz3Var instanceof tz3)) {
            return null;
        }
        return (tu7) e02.u0((List) ((tz3) wz3Var).a);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof rz3);
    }

    public final int hashCode() {
        return -2128816133;
    }

    public final String toString() {
        return "Single";
    }
}
