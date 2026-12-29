package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ix8 {
    public final fc3 a;
    public final s68 b;

    public ix8(fc3 fc3Var, s68 s68Var) {
        this.a = fc3Var;
        this.b = s68Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, oj2 oj2Var) {
        hx8 hx8Var;
        if (oj2Var instanceof hx8) {
            hx8Var = (hx8) oj2Var;
            int i = hx8Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                hx8Var.F = i - Integer.MIN_VALUE;
            } else {
                hx8Var = new hx8(this, oj2Var);
            }
        } else {
            hx8Var = new hx8(this, oj2Var);
        }
        Object obj = hx8Var.D;
        int i2 = hx8Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        if (!((u68) this.b).a()) {
            return new tw8(new ox1((byte) 7));
        }
        hx8Var.F = 1;
        Object objU = ((ap) this.a).u(str, hx8Var);
        il2 il2Var = il2.D;
        return objU == il2Var ? il2Var : objU;
    }
}
