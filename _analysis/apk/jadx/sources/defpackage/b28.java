package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b28 implements t54 {
    public final /* synthetic */ fp1 D;
    public final /* synthetic */ int E;

    public b28(fp1 fp1Var, int i) {
        this.D = fp1Var;
        this.E = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.t54
    public final Object collect(u54 u54Var, mj2 mj2Var) throws Throwable {
        z18 z18Var;
        if (mj2Var instanceof z18) {
            z18Var = (z18) mj2Var;
            int i = z18Var.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                z18Var.E = i - Integer.MIN_VALUE;
            } else {
                z18Var = new z18(this, mj2Var);
            }
        } else {
            z18Var = new z18(this, mj2Var);
        }
        Object obj = z18Var.D;
        int i2 = z18Var.E;
        byte b = 1;
        if (i2 == 0) {
            jy0.F(obj);
            k12 k12Var = new k12(u54Var, this.E, b);
            z18Var.E = 1;
            Object objCollect = this.D.collect(k12Var, z18Var);
            il2 il2Var = il2.D;
            if (objCollect == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        return oab.a;
    }
}
