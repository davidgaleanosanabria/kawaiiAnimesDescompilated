package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class hs {
    public final js a;
    public final fs b;

    public hs(js jsVar, fs fsVar) {
        jsVar.getClass();
        fsVar.getClass();
        this.a = jsVar;
        this.b = fsVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kbb kbbVar, mj2 mj2Var) {
        gs gsVar;
        p69 p69Var;
        kbb kbbVar2;
        p69 p69Var2;
        p69 p69Var3;
        if (mj2Var instanceof gs) {
            gsVar = (gs) mj2Var;
            int i = gsVar.J;
            if ((i & Integer.MIN_VALUE) != 0) {
                gsVar.J = i - Integer.MIN_VALUE;
            } else {
                gsVar = new gs(this, mj2Var);
            }
        } else {
            gsVar = new gs(this, mj2Var);
        }
        Object objA = gsVar.H;
        int i2 = gsVar.J;
        nd1 nd1VarH = null;
        if (i2 == 0) {
            jy0.F(objA);
            ibb ibbVarZ = nbb.z();
            ibbVarZ.getClass();
            p69Var = new p69((Object) ibbVarZ, (byte) 7);
            gsVar.D = kbbVar;
            gsVar.E = p69Var;
            gsVar.F = p69Var;
            gsVar.G = p69Var;
            gsVar.J = 1;
            objA = this.a.a(gsVar);
            il2 il2Var = il2.D;
            if (objA == il2Var) {
                return il2Var;
            }
            kbbVar2 = kbbVar;
            p69Var2 = p69Var;
            p69Var3 = p69Var2;
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p69Var2 = gsVar.G;
            p69Var = gsVar.F;
            p69Var3 = gsVar.E;
            kbbVar2 = gsVar.D;
            jy0.F(objA);
        }
        mbb mbbVar = (mbb) objA;
        p69Var2.getClass();
        mbbVar.getClass();
        ibb ibbVar = (ibb) p69Var2.E;
        ibbVar.d();
        ((nbb) ibbVar.E).D(mbbVar);
        p69Var.getClass();
        ibb ibbVar2 = (ibb) p69Var.E;
        kbbVar2.getClass();
        ibbVar2.d();
        ((nbb) ibbVar2.E).C(kbbVar2);
        if (!kbbVar2.z()) {
            boolean zA = kbbVar2.A();
            fs fsVar = this.b;
            if (((u00) fsVar.a).d().K().E()) {
                byte[] bArrA = fsVar.b.a(!zA ? 1 : 0);
                if (bArrA != null) {
                    nd1VarH = qd1.h(bArrA, 0, bArrA.length);
                }
            }
            if (nd1VarH != null) {
                ibbVar2.d();
                ((nbb) ibbVar2.E).B(nd1VarH);
            }
        }
        return (nbb) ((ibb) p69Var3.E).b();
    }
}
