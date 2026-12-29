package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qr {
    public final z52 a;
    public final hs b;

    public qr(z52 z52Var, hs hsVar) {
        z52Var.getClass();
        hsVar.getClass();
        this.a = z52Var;
        this.b = hsVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(oj2 oj2Var) {
        pr prVar;
        if (oj2Var instanceof pr) {
            prVar = (pr) oj2Var;
            int i = prVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                prVar.F = i - Integer.MIN_VALUE;
            } else {
                prVar = new pr(this, oj2Var);
            }
        } else {
            prVar = new pr(this, oj2Var);
        }
        Object objA = prVar.D;
        int i2 = prVar.F;
        il2 il2Var = il2.D;
        if (i2 == 0) {
            jy0.F(objA);
            prVar.F = 1;
            objA = this.a.a(prVar);
            if (objA != il2Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                jy0.F(objA);
                return objA;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(objA);
        s65 s65Var = (s65) objA;
        jbb jbbVarB = kbb.B();
        jbbVarB.getClass();
        s65Var.getClass();
        jbbVarB.d();
        ((kbb) jbbVarB.E).J(s65Var);
        kbb kbbVar = (kbb) jbbVarB.b();
        prVar.F = 2;
        Object objA2 = this.b.a(kbbVar, prVar);
        return objA2 == il2Var ? il2Var : objA2;
    }
}
