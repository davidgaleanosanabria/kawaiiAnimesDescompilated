package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class la8 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final f90 f;
    public final int g;

    public la8(int i, String str, String str2, String str3, String str4, f90 f90Var, int i2) {
        str.getClass();
        str4.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = f90Var;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la8)) {
            return false;
        }
        la8 la8Var = (la8) obj;
        return this.a == la8Var.a && vc5.c(this.b, la8Var.b) && vc5.c(this.c, la8Var.c) && vc5.c(this.d, la8Var.d) && vc5.c(this.e, la8Var.e) && this.f == la8Var.f && this.g == la8Var.g;
    }

    public final int hashCode() {
        int iE = ll7.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return Integer.hashCode(this.g) + ((this.f.hashCode() + ll7.e((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.e)) * 31);
    }

    public final String toString() {
        StringBuilder sbQ = rz1.q(this.a, "ProfileAnimeItem(animeId=", ", name=", this.b, ", nameAlternative=");
        rz1.z(sbQ, this.c, ", poster=", this.d, ", updatedAt=");
        sbQ.append(this.e);
        sbQ.append(", type=");
        sbQ.append(this.f);
        sbQ.append(", episodeCount=");
        return rz1.l(sbQ, this.g, ")");
    }
}
