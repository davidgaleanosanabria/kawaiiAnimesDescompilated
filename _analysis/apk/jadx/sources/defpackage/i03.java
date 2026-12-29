package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i03 {
    public final fc3 a;

    public i03(fc3 fc3Var) {
        this.a = fc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, oj2 oj2Var) {
        h03 h03Var;
        if (oj2Var instanceof h03) {
            h03Var = (h03) oj2Var;
            int i = h03Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                h03Var.F = i - Integer.MIN_VALUE;
            } else {
                h03Var = new h03(this, oj2Var);
            }
        } else {
            h03Var = new h03(this, oj2Var);
        }
        Object obj = h03Var.D;
        int i2 = h03Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        h03Var.F = 1;
        Object objF = ((ap) this.a).f(str, h03Var);
        il2 il2Var = il2.D;
        return objF == il2Var ? il2Var : objF;
    }
}
