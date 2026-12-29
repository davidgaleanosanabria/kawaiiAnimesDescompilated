package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ch6 {
    public final tq0 a;

    public ch6(tq0 tq0Var) {
        this.a = tq0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, oj2 oj2Var) {
        bh6 bh6Var;
        if (oj2Var instanceof bh6) {
            bh6Var = (bh6) oj2Var;
            int i = bh6Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                bh6Var.F = i - Integer.MIN_VALUE;
            } else {
                bh6Var = new bh6(this, oj2Var);
            }
        } else {
            bh6Var = new bh6(this, oj2Var);
        }
        Object obj = bh6Var.D;
        int i2 = bh6Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        bh6Var.F = 1;
        Object objM = this.a.m(str, str2, bh6Var);
        il2 il2Var = il2.D;
        return objM == il2Var ? il2Var : objM;
    }
}
