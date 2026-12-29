package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ik8 {
    public final fc3 a;
    public final s68 b;

    public ik8(fc3 fc3Var, s68 s68Var) {
        this.a = fc3Var;
        this.b = s68Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(int i, String str, String str2, int i2, int i3, int i4, oj2 oj2Var) {
        hk8 hk8Var;
        if (oj2Var instanceof hk8) {
            hk8Var = (hk8) oj2Var;
            int i5 = hk8Var.F;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                hk8Var.F = i5 - Integer.MIN_VALUE;
            } else {
                hk8Var = new hk8(this, oj2Var);
            }
        } else {
            hk8Var = new hk8(this, oj2Var);
        }
        hk8 hk8Var2 = hk8Var;
        Object obj = hk8Var2.D;
        int i6 = hk8Var2.F;
        if (i6 != 0) {
            if (i6 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        if (!((u68) this.b).a()) {
            return new tw8(new ox1((byte) 7));
        }
        hk8Var2.F = 1;
        Object objO = ((ap) this.a).o(i, str, str2, i2, i3, i4, hk8Var2);
        il2 il2Var = il2.D;
        return objO == il2Var ? il2Var : objO;
    }
}
