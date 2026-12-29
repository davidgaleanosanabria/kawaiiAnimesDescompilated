package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class b74 implements u54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ge4 E;
    public final /* synthetic */ yo8 F;

    public /* synthetic */ b74(ge4 ge4Var, yo8 yo8Var, byte b) {
        this.D = b;
        this.E = ge4Var;
        this.F = yo8Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        a74 a74Var;
        e74 e74Var;
        byte b = this.D;
        yo8 yo8Var = this.F;
        oab oabVar = oab.a;
        ge4 ge4Var = this.E;
        il2 il2Var = il2.D;
        switch (b) {
            case 0:
                if (mj2Var instanceof a74) {
                    a74Var = (a74) mj2Var;
                    int i = a74Var.E;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        a74Var.E = i - Integer.MIN_VALUE;
                    } else {
                        a74Var = new a74(this, mj2Var);
                    }
                } else {
                    a74Var = new a74(this, mj2Var);
                }
                Object objInvoke = a74Var.D;
                int i2 = a74Var.E;
                if (i2 == 0) {
                    jy0.F(objInvoke);
                    a74Var.G = obj;
                    a74Var.E = 1;
                    objInvoke = ge4Var.invoke(obj, a74Var);
                    if (objInvoke == il2Var) {
                        return il2Var;
                    }
                } else {
                    if (i2 != 1) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = a74Var.G;
                    jy0.F(objInvoke);
                }
                if (!((Boolean) objInvoke).booleanValue()) {
                    return oabVar;
                }
                yo8Var.D = obj;
                throw new g(this);
            default:
                if (mj2Var instanceof e74) {
                    e74Var = (e74) mj2Var;
                    int i3 = e74Var.E;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        e74Var.E = i3 - Integer.MIN_VALUE;
                    } else {
                        e74Var = new e74(this, mj2Var);
                    }
                } else {
                    e74Var = new e74(this, mj2Var);
                }
                Object objInvoke2 = e74Var.D;
                int i4 = e74Var.E;
                if (i4 == 0) {
                    jy0.F(objInvoke2);
                    e74Var.G = obj;
                    e74Var.E = 1;
                    objInvoke2 = ge4Var.invoke(obj, e74Var);
                    if (objInvoke2 == il2Var) {
                        return il2Var;
                    }
                } else {
                    if (i4 != 1) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = e74Var.G;
                    jy0.F(objInvoke2);
                }
                if (!((Boolean) objInvoke2).booleanValue()) {
                    return oabVar;
                }
                yo8Var.D = obj;
                throw new g(this);
        }
    }
}
