package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zt1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final gu1 g;

    public zt1(String str, String str2, String str3, String str4, String str5, String str6, gu1 gu1Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = gu1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt1)) {
            return false;
        }
        zt1 zt1Var = (zt1) obj;
        return this.a.equals(zt1Var.a) && this.b.equals(zt1Var.b) && this.c.equals(zt1Var.c) && this.d.equals(zt1Var.d) && this.e.equals(zt1Var.e) && this.f.equals(zt1Var.f) && this.g == zt1Var.g;
    }

    public final int hashCode() {
        return this.g.hashCode() + ll7.e(ll7.e(ll7.e(ll7.e(ll7.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbS = rz1.s("ChristmasGreeting(storageKey=", this.a, ", badge=", this.b, ", title=");
        rz1.z(sbS, this.c, ", verse=", this.d, ", verseRef=");
        rz1.z(sbS, this.e, ", message=", this.f, ", kind=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
