package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ku0 {
    public long a;
    public String b;
    public nu0 c;
    public xu0 d;
    public yu0 e;
    public cv0 f;
    public byte g;

    public final lu0 a() {
        String str;
        nu0 nu0Var;
        xu0 xu0Var;
        if (this.g == 1 && (str = this.b) != null && (nu0Var = this.c) != null && (xu0Var = this.d) != null) {
            return new lu0(this.a, str, nu0Var, xu0Var, this.e, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.g & 1) == 0) {
            sb.append(" timestamp");
        }
        if (this.b == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" app");
        }
        if (this.d == null) {
            sb.append(" device");
        }
        fi3.n(rz1.m(sb, "Missing required properties:"));
        return null;
    }
}
