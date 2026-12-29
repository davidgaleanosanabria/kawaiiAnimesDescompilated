package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ml1 {
    public final String a;
    public final String b;
    public final ll1 c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public ml1(String str, String str2, ll1 ll1Var, String str3, String str4, String str5, String str6) {
        str.getClass();
        ll1Var.getClass();
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = ll1Var;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ml1)) {
            return false;
        }
        ml1 ml1Var = (ml1) obj;
        return vc5.c(this.a, ml1Var.a) && vc5.c(this.b, ml1Var.b) && this.c == ml1Var.c && vc5.c(this.d, ml1Var.d) && vc5.c(this.e, ml1Var.e) && vc5.c(this.f, ml1Var.f) && vc5.c(this.g, ml1Var.g);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ll7.e(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        return this.g.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rz1.s("CastDevice(id=", this.a, ", name=", this.b, ", type=");
        sbS.append(this.c);
        sbS.append(", manufacturer=");
        sbS.append(this.d);
        sbS.append(", model=");
        rz1.z(sbS, this.e, ", address=", this.f, ", stableId=");
        return rz1.o(sbS, this.g, ")");
    }

    public /* synthetic */ ml1(String str, String str2, ll1 ll1Var, String str3, String str4, String str5, int i) {
        this(str, str2, ll1Var, (String) null, (i & 16) != 0 ? null : str3, str4, str5);
    }
}
