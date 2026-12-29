package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface dn1 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static Enum a(dn1 dn1Var, oj2 oj2Var) {
        cn1 cn1Var;
        if (oj2Var instanceof cn1) {
            cn1Var = (cn1) oj2Var;
            int i = cn1Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                cn1Var.F = i - Integer.MIN_VALUE;
            } else {
                cn1Var = new cn1(dn1Var, oj2Var);
            }
        } else {
            cn1Var = new cn1(dn1Var, oj2Var);
        }
        Object obj = cn1Var.D;
        int i2 = cn1Var.F;
        if (i2 == 0) {
            jy0.F(obj);
            cn1Var.F = 1;
            oab oabVar = oab.a;
            il2 il2Var = il2.D;
            if (oabVar == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        return kn1.D;
    }
}
