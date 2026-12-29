package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class j61 implements h44 {
    public final /* synthetic */ rmb a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ q03 c;
    public final /* synthetic */ pda d;
    public final /* synthetic */ sd4 e;

    public j61(rmb rmbVar, xn9 xn9Var, q03 q03Var, pda pdaVar, sd4 sd4Var) {
        this.a = rmbVar;
        this.b = xn9Var;
        this.c = q03Var;
        this.d = pdaVar;
        this.e = sd4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.h44
    public final Object a(p79 p79Var, float f, mj2 mj2Var) {
        i61 i61Var;
        xn9 xn9Var = this.b;
        kh khVar = xn9Var.e;
        if (mj2Var instanceof i61) {
            i61Var = (i61) mj2Var;
            int i = i61Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                i61Var.F = i - Integer.MIN_VALUE;
            } else {
                i61Var = new i61(this, (oj2) mj2Var);
            }
        } else {
            i61Var = new i61(this, (oj2) mj2Var);
        }
        Object objA = i61Var.D;
        int i2 = i61Var.F;
        sd4 sd4Var = this.e;
        try {
            if (i2 == 0) {
                jy0.F(objA);
                float f2 = this.a.f();
                float fJ = uc5.j(f, -f2, f2);
                if (fJ > 0.0f) {
                    mu2 mu2VarC = khVar.c();
                    yn9 yn9Var = yn9.D;
                    if (mu2VarC.c(yn9Var)) {
                        float fMax = Math.max(0.0f, khVar.c().f(yn9Var) - khVar.f());
                        q03 q03Var = this.c;
                        float fS0 = q03Var.s0(125.0f);
                        if (fMax < fS0) {
                            float f3 = fMax / fS0;
                            fJ *= f3 * f3;
                            float fS1 = q03Var.s0(125.0f);
                            if (f >= fS1) {
                                fJ = Math.max(fJ, fS1);
                            }
                        }
                    }
                }
                pda pdaVar = this.d;
                i61Var.F = 1;
                objA = pdaVar.a(p79Var, fJ, i61Var);
                il2 il2Var = il2.D;
                if (objA == il2Var) {
                    return il2Var;
                }
            } else {
                if (i2 != 1) {
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(objA);
            }
            float fFloatValue = ((Number) objA).floatValue();
            if (!xn9Var.e()) {
                sd4Var.invoke();
            }
            return new Float(fFloatValue);
        } catch (Throwable th) {
            if (!xn9Var.e()) {
                sd4Var.invoke();
            }
            throw th;
        }
    }
}
