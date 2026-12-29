package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gr8 {
    public final tq0 a;

    public gr8(tq0 tq0Var) {
        this.a = tq0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, String str3, oj2 oj2Var) {
        fr8 fr8Var;
        if (oj2Var instanceof fr8) {
            fr8Var = (fr8) oj2Var;
            int i = fr8Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                fr8Var.F = i - Integer.MIN_VALUE;
            } else {
                fr8Var = new fr8(this, oj2Var);
            }
        } else {
            fr8Var = new fr8(this, oj2Var);
        }
        Object obj = fr8Var.D;
        int i2 = fr8Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        fr8Var.F = 1;
        Object objS = this.a.s(str, str2, str3, fr8Var);
        il2 il2Var = il2.D;
        return objS == il2Var ? il2Var : objS;
    }
}
