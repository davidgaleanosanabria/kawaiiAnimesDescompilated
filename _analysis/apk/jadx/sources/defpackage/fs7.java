package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fs7 {
    public final fc3 a;

    public fs7(fc3 fc3Var) {
        this.a = fc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, oj2 oj2Var) {
        es7 es7Var;
        if (oj2Var instanceof es7) {
            es7Var = (es7) oj2Var;
            int i = es7Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                es7Var.F = i - Integer.MIN_VALUE;
            } else {
                es7Var = new es7(this, oj2Var);
            }
        } else {
            es7Var = new es7(this, oj2Var);
        }
        Object obj = es7Var.D;
        int i2 = es7Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        es7Var.F = 1;
        Object objM = ((ap) this.a).m(str, es7Var);
        il2 il2Var = il2.D;
        return objM == il2Var ? il2Var : objM;
    }
}
