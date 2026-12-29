package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class t7a implements ul9 {
    public final ul9 D;
    public final ge4 E;

    public t7a(ul9 ul9Var, ge4 ge4Var) {
        this.D = ul9Var;
        this.E = ge4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.t54
    public final Object collect(u54 u54Var, mj2 mj2Var) {
        s7a s7aVar;
        if (mj2Var instanceof s7a) {
            s7aVar = (s7a) mj2Var;
            int i = s7aVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                s7aVar.F = i - Integer.MIN_VALUE;
            } else {
                s7aVar = new s7a(this, mj2Var);
            }
        } else {
            s7aVar = new s7a(this, mj2Var);
        }
        Object obj = s7aVar.D;
        int i2 = s7aVar.F;
        if (i2 == 0) {
            jy0.F(obj);
            r7a r7aVar = new r7a(u54Var, this.E);
            s7aVar.F = 1;
            Object objCollect = this.D.collect(r7aVar, s7aVar);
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
        bv2.f();
        return null;
    }
}
