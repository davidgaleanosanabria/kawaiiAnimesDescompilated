package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class a64 implements u54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ca8 E;

    public /* synthetic */ a64(ca8 ca8Var, byte b) {
        this.D = b;
        this.E = ca8Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        e64 e64Var;
        byte b = this.D;
        oab oabVar = oab.a;
        ca8 ca8Var = this.E;
        il2 il2Var = il2.D;
        switch (b) {
            case 0:
                Object objC = ((ba8) ca8Var).G.c(mj2Var, obj);
                return objC == il2Var ? objC : oabVar;
            default:
                if (mj2Var instanceof e64) {
                    e64Var = (e64) mj2Var;
                    int i = e64Var.F;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        e64Var.F = i - Integer.MIN_VALUE;
                    } else {
                        e64Var = new e64(this, mj2Var);
                    }
                } else {
                    e64Var = new e64(this, mj2Var);
                }
                Object obj2 = e64Var.D;
                int i2 = e64Var.F;
                if (i2 != 0) {
                    if (i2 == 1) {
                        jy0.F(obj2);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj2);
                if (obj == null) {
                    obj = qh0.G;
                }
                e64Var.F = 1;
                return ((ba8) ca8Var).G.c(e64Var, obj) == il2Var ? il2Var : oabVar;
        }
    }
}
