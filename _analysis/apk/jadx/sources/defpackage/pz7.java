package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pz7 implements t54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ xn E;
    public final /* synthetic */ uz7 F;

    public /* synthetic */ pz7(xn xnVar, uz7 uz7Var, byte b) {
        this.D = b;
        this.E = xnVar;
        this.F = uz7Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t54
    public final Object collect(u54 u54Var, mj2 mj2Var) {
        mz7 mz7Var;
        qz7 qz7Var;
        byte b = this.D;
        oab oabVar = oab.a;
        uz7 uz7Var = this.F;
        xn xnVar = this.E;
        il2 il2Var = il2.D;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (mj2Var instanceof mz7) {
                    mz7Var = (mz7) mj2Var;
                    int i = mz7Var.E;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        mz7Var.E = i - Integer.MIN_VALUE;
                    } else {
                        mz7Var = new mz7(this, mj2Var);
                    }
                } else {
                    mz7Var = new mz7(this, mj2Var);
                }
                Object obj = mz7Var.D;
                int i2 = mz7Var.E;
                if (i2 == 0) {
                    jy0.F(obj);
                    oz7 oz7Var = new oz7(u54Var, uz7Var, (byte) 0);
                    mz7Var.E = 1;
                    return xnVar.collect(oz7Var, mz7Var) == il2Var ? il2Var : oabVar;
                }
                if (i2 == 1) {
                    jy0.F(obj);
                    return oabVar;
                }
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (mj2Var instanceof qz7) {
                    qz7Var = (qz7) mj2Var;
                    int i3 = qz7Var.E;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        qz7Var.E = i3 - Integer.MIN_VALUE;
                    } else {
                        qz7Var = new qz7(this, mj2Var);
                    }
                } else {
                    qz7Var = new qz7(this, mj2Var);
                }
                Object obj2 = qz7Var.D;
                int i4 = qz7Var.E;
                if (i4 == 0) {
                    jy0.F(obj2);
                    oz7 oz7Var2 = new oz7(u54Var, uz7Var, b2);
                    qz7Var.E = 1;
                    return xnVar.collect(oz7Var2, qz7Var) == il2Var ? il2Var : oabVar;
                }
                if (i4 == 1) {
                    jy0.F(obj2);
                    return oabVar;
                }
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
