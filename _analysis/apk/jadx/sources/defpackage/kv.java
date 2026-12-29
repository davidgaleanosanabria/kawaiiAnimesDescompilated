package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kv {
    public final vg7 a;
    public final yab b;

    public kv(vg7 vg7Var, yab yabVar) {
        vg7Var.getClass();
        yabVar.getClass();
        this.a = vg7Var;
        this.b = yabVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(String str, mj2 mj2Var) throws oh0 {
        gv gvVar;
        if (mj2Var instanceof gv) {
            gvVar = (gv) mj2Var;
            int i = gvVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                gvVar.F = i - Integer.MIN_VALUE;
            } else {
                gvVar = new gv(this, mj2Var);
            }
        } else {
            gvVar = new gv(this, mj2Var);
        }
        Object objM = gvVar.D;
        int i2 = gvVar.F;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i2 == 0) {
            jy0.F(objM);
            yab yabVar = this.b;
            yabVar.getClass();
            yabVar.a(3);
            byte b = 0;
            t7a t7aVar = new t7a(this.a.d, new hv(this, str, objArr2 == true ? 1 : 0, b));
            iv ivVar = new iv(str, objArr == true ? 1 : 0, b);
            gvVar.F = 1;
            objM = pm6.m(t7aVar, ivVar, gvVar);
            il2 il2Var = il2.D;
            if (objM == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(objM);
        }
        xg7 xg7Var = (xg7) (((xg7) objM).a != wg7.D ? objM : null);
        if (xg7Var == null) {
            return oab.a;
        }
        throw new oh0("Error loading offerwall ad: " + xg7Var.a, (byte) 10);
    }
}
