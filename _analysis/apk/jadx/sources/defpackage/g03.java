package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g03 {
    public final jfb a;

    public g03(jfb jfbVar) {
        this.a = jfbVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, oj2 oj2Var) {
        f03 f03Var;
        if (oj2Var instanceof f03) {
            f03Var = (f03) oj2Var;
            int i2 = f03Var.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f03Var.F = i2 - Integer.MIN_VALUE;
            } else {
                f03Var = new f03(this, oj2Var);
            }
        } else {
            f03Var = new f03(this, oj2Var);
        }
        Object obj = f03Var.D;
        int i3 = f03Var.F;
        if (i3 != 0) {
            if (i3 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        f03Var.F = 1;
        Object objJ = ((thb) this.a).j(i, f03Var);
        il2 il2Var = il2.D;
        return objJ == il2Var ? il2Var : objJ;
    }
}
