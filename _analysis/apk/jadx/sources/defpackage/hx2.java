package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hx2 implements f89 {
    public final vd4 a;
    public final gx2 b = new gx2(this);
    public final v37 c = new v37();
    public final sp7 d;
    public final sp7 e;
    public final sp7 f;

    public hx2(vd4 vd4Var) {
        this.a = vd4Var;
        Boolean bool = Boolean.FALSE;
        this.d = bw9.a(bool);
        this.e = bw9.a(bool);
        this.f = bw9.a(bool);
    }

    @Override // defpackage.f89
    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // defpackage.f89
    public final Object b(p37 p37Var, ge4 ge4Var, oj2 oj2Var) {
        Object objL = t6b.l(new y((Object) this, (Object) p37Var, (Object) ge4Var, (mj2) null, (byte) 26), oj2Var);
        return objL == il2.D ? objL : oab.a;
    }

    @Override // defpackage.f89
    public final float e(float f) {
        return ((Number) this.a.invoke(Float.valueOf(f))).floatValue();
    }
}
