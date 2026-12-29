package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e84 implements u54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ u54 E;
    public final /* synthetic */ xk2 F;

    public /* synthetic */ e84(u54 u54Var, xk2 xk2Var, byte b) {
        this.D = b;
        this.E = u54Var;
        this.F = xk2Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        d84 d84Var;
        f84 f84Var;
        byte b = this.D;
        oab oabVar = oab.a;
        xk2 xk2Var = this.F;
        u54 u54Var = this.E;
        il2 il2Var = il2.D;
        byte b2 = 1;
        byte b3 = 2;
        mj2 mj2Var2 = null;
        switch (b) {
            case 0:
                if (mj2Var instanceof d84) {
                    d84Var = (d84) mj2Var;
                    int i = d84Var.E;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        d84Var.E = i - Integer.MIN_VALUE;
                    } else {
                        d84Var = new d84(this, mj2Var);
                    }
                } else {
                    d84Var = new d84(this, mj2Var);
                }
                Object objE0 = d84Var.D;
                int i2 = d84Var.E;
                if (i2 == 0) {
                    jy0.F(objE0);
                    c84 c84Var = new c84((zj8) obj, mj2Var2, b2);
                    d84Var.F = u54Var;
                    d84Var.E = 1;
                    objE0 = q61.e0(xk2Var, c84Var, d84Var);
                    if (objE0 != il2Var) {
                    }
                    return il2Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        jy0.F(objE0);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = d84Var.F;
                jy0.F(objE0);
                d84Var.F = null;
                d84Var.E = 2;
                if (u54Var.emit(objE0, d84Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
            default:
                if (mj2Var instanceof f84) {
                    f84Var = (f84) mj2Var;
                    int i3 = f84Var.E;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        f84Var.E = i3 - Integer.MIN_VALUE;
                    } else {
                        f84Var = new f84(this, mj2Var);
                    }
                } else {
                    f84Var = new f84(this, mj2Var);
                }
                Object objE1 = f84Var.D;
                int i4 = f84Var.E;
                if (i4 == 0) {
                    jy0.F(objE1);
                    c84 c84Var2 = new c84((zj8) obj, mj2Var2, b3);
                    f84Var.F = u54Var;
                    f84Var.E = 1;
                    objE1 = q61.e0(xk2Var, c84Var2, f84Var);
                    if (objE1 != il2Var) {
                    }
                    return il2Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        jy0.F(objE1);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u54Var = f84Var.F;
                jy0.F(objE1);
                f84Var.F = null;
                f84Var.E = 2;
                if (u54Var.emit(objE1, f84Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
        }
    }
}
