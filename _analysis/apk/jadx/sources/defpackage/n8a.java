package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class n8a implements a35 {
    public final v15 a;
    public final r25 b;
    public final oq2 c;
    public final dt6 d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public n8a(v15 v15Var, r25 r25Var, oq2 oq2Var, dt6 dt6Var, String str, boolean z, boolean z2) {
        this.a = v15Var;
        this.b = r25Var;
        this.c = oq2Var;
        this.d = dt6Var;
        this.e = str;
        this.f = z;
        this.g = z2;
    }

    @Override // defpackage.a35
    public final v15 a() {
        return this.a;
    }

    @Override // defpackage.a35
    public final r25 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n8a)) {
            return false;
        }
        n8a n8aVar = (n8a) obj;
        return this.a.equals(n8aVar.a) && this.b.equals(n8aVar.b) && this.c == n8aVar.c && vc5.c(this.d, n8aVar.d) && vc5.c(this.e, n8aVar.e) && this.f == n8aVar.f && this.g == n8aVar.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        dt6 dt6Var = this.d;
        int iHashCode2 = (iHashCode + (dt6Var == null ? 0 : dt6Var.hashCode())) * 31;
        String str = this.e;
        return Boolean.hashCode(this.g) + rz1.e((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuccessResult(image=");
        sb.append(this.a);
        sb.append(", request=");
        sb.append(this.b);
        sb.append(", dataSource=");
        sb.append(this.c);
        sb.append(", memoryCacheKey=");
        sb.append(this.d);
        sb.append(", diskCacheKey=");
        sb.append(this.e);
        sb.append(", isSampled=");
        sb.append(this.f);
        sb.append(", isPlaceholderCached=");
        return ll7.p(")", sb, this.g);
    }
}
