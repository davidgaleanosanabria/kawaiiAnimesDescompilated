package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class i64 implements t54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ t54 E;
    public final /* synthetic */ ie4 F;

    public /* synthetic */ i64(t54 t54Var, ie4 ie4Var, byte b) {
        this.D = b;
        this.E = t54Var;
        this.F = ie4Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.t54
    public final Object collect(u54 u54Var, mj2 mj2Var) throws Throwable {
        h64 h64Var;
        o29 o29Var;
        o29 o29Var2;
        Throwable th;
        l64 l64Var;
        byte b = this.D;
        oab oabVar = oab.a;
        ie4 ie4Var = this.F;
        t54 t54Var = this.E;
        Object obj = il2.D;
        switch (b) {
            case 0:
                if (mj2Var instanceof h64) {
                    h64Var = (h64) mj2Var;
                    int i = h64Var.E;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        h64Var.E = i - Integer.MIN_VALUE;
                    } else {
                        h64Var = new h64(this, mj2Var);
                    }
                } else {
                    h64Var = new h64(this, mj2Var);
                }
                Object obj2 = h64Var.D;
                int i2 = h64Var.E;
                try {
                    try {
                        if (i2 == 0) {
                            jy0.F(obj2);
                            h64Var.G = u54Var;
                            h64Var.E = 1;
                            if (t54Var.collect(u54Var, h64Var) != obj) {
                            }
                            return obj;
                        }
                        if (i2 != 1) {
                            if (i2 == 2) {
                                Throwable th2 = (Throwable) h64Var.H;
                                jy0.F(obj2);
                                throw th2;
                            }
                            if (i2 != 3) {
                                fi3.n("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            o29Var2 = (o29) h64Var.H;
                            try {
                                jy0.F(obj2);
                                o29Var2.releaseIntercepted();
                                return oabVar;
                            } catch (Throwable th3) {
                                th = th3;
                                o29Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        u54Var = h64Var.G;
                        jy0.F(obj2);
                        h64Var.G = null;
                        h64Var.H = o29Var;
                        h64Var.E = 3;
                        if (ie4Var.invoke(o29Var, null, h64Var) != obj) {
                            o29Var2 = o29Var;
                            o29Var2.releaseIntercepted();
                            return oabVar;
                        }
                    } catch (Throwable th4) {
                        o29Var2 = o29Var;
                        th = th4;
                        o29Var2.releaseIntercepted();
                        throw th;
                    }
                    o29Var = new o29(u54Var, h64Var.getContext());
                } catch (Throwable th5) {
                    vma vmaVar = new vma(th5);
                    h64Var.G = null;
                    h64Var.H = th5;
                    h64Var.E = 2;
                    if (uc5.N(vmaVar, ie4Var, th5, h64Var) != obj) {
                        throw th5;
                    }
                }
                return obj;
            default:
                if (mj2Var instanceof l64) {
                    l64Var = (l64) mj2Var;
                    int i3 = l64Var.E;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        l64Var.E = i3 - Integer.MIN_VALUE;
                    } else {
                        l64Var = new l64(this, mj2Var);
                    }
                } else {
                    l64Var = new l64(this, mj2Var);
                }
                Object objD = l64Var.D;
                int i4 = l64Var.E;
                if (i4 == 0) {
                    jy0.F(objD);
                    l64Var.G = u54Var;
                    l64Var.E = 1;
                    objD = vc5.d(t54Var, u54Var, l64Var);
                    if (objD != obj) {
                    }
                    return obj;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        jy0.F(objD);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = l64Var.G;
                jy0.F(objD);
                Throwable th6 = (Throwable) objD;
                if (th6 == null) {
                    return oabVar;
                }
                l64Var.G = null;
                l64Var.E = 2;
                if (ie4Var.invoke(u54Var, th6, l64Var) != obj) {
                    return oabVar;
                }
                return obj;
        }
    }
}
