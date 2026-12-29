package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bp3 {
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final boolean e;
    public final String f;

    public bp3(int i, int i2, int i3, String str, boolean z, String str2) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = z;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp3)) {
            return false;
        }
        bp3 bp3Var = (bp3) obj;
        return this.a == bp3Var.a && this.b == bp3Var.b && this.c == bp3Var.c && vc5.c(this.d, bp3Var.d) && this.e == bp3Var.e && vc5.c(this.f, bp3Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + rz1.e(ll7.e(rz1.d(this.c, rz1.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = dl4.s("Episode(id=", this.a, ", number=", this.b, ", animeId=");
        hb6.w(sbS, this.c, ", createdAt=", this.d, ", adRewarded=");
        sbS.append(this.e);
        sbS.append(", updatedAt=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
