package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xq8 {
    public final jfb a;

    public xq8(jfb jfbVar) {
        this.a = jfbVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(oj2 oj2Var) {
        wq8 wq8Var;
        if (oj2Var instanceof wq8) {
            wq8Var = (wq8) oj2Var;
            int i = wq8Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                wq8Var.F = i - Integer.MIN_VALUE;
            } else {
                wq8Var = new wq8(this, oj2Var);
            }
        } else {
            wq8Var = new wq8(this, oj2Var);
        }
        Object obj = wq8Var.D;
        int i2 = wq8Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        wq8Var.F = 1;
        Object objN = ((thb) this.a).n(wq8Var);
        il2 il2Var = il2.D;
        return objN == il2Var ? il2Var : objN;
    }
}
