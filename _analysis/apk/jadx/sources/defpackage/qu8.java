package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qu8 {
    public final tq0 a;

    public qu8(tq0 tq0Var) {
        this.a = tq0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, oj2 oj2Var) {
        pu8 pu8Var;
        if (oj2Var instanceof pu8) {
            pu8Var = (pu8) oj2Var;
            int i = pu8Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                pu8Var.F = i - Integer.MIN_VALUE;
            } else {
                pu8Var = new pu8(this, oj2Var);
            }
        } else {
            pu8Var = new pu8(this, oj2Var);
        }
        Object obj = pu8Var.D;
        int i2 = pu8Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        pu8Var.F = 1;
        Object objX = this.a.x(str, pu8Var);
        il2 il2Var = il2.D;
        return objX == il2Var ? il2Var : objX;
    }
}
