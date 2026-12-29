package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class n60 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final f90 h;
    public final e90 i;
    public final List j;
    public final String k;
    public final double l;
    public final String m;
    public final int n;
    public final Integer o;
    public final Integer p;
    public final List q;
    public final long r;
    public final String s;
    public final int t;

    public n60(int i, String str, String str2, String str3, String str4, String str5, String str6, f90 f90Var, e90 e90Var, List list, String str7, double d, String str8, int i2, Integer num, Integer num2, List list2, long j, String str9, int i3) {
        str.getClass();
        f90Var.getClass();
        e90Var.getClass();
        list.getClass();
        list2.getClass();
        str9.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = f90Var;
        this.i = e90Var;
        this.j = list;
        this.k = str7;
        this.l = d;
        this.m = str8;
        this.n = i2;
        this.o = num;
        this.p = num2;
        this.q = list2;
        this.r = j;
        this.s = str9;
        this.t = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        return this.a == n60Var.a && vc5.c(this.b, n60Var.b) && vc5.c(this.c, n60Var.c) && vc5.c(this.d, n60Var.d) && vc5.c(this.e, n60Var.e) && vc5.c(this.f, n60Var.f) && vc5.c(this.g, n60Var.g) && this.h == n60Var.h && this.i == n60Var.i && vc5.c(this.j, n60Var.j) && vc5.c(this.k, n60Var.k) && Double.compare(this.l, n60Var.l) == 0 && vc5.c(this.m, n60Var.m) && this.n == n60Var.n && vc5.c(this.o, n60Var.o) && vc5.c(this.p, n60Var.p) && vc5.c(this.q, n60Var.q) && this.r == n60Var.r && vc5.c(this.s, n60Var.s) && this.t == n60Var.t;
    }

    public final int hashCode() {
        int iE = ll7.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iG = ll7.g(this.j, (this.i.hashCode() + ((this.h.hashCode() + ((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31)) * 31, 31);
        String str6 = this.k;
        int iHashCode5 = (Double.hashCode(this.l) + ((iG + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31;
        String str7 = this.m;
        int iD = rz1.d(this.n, (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31, 31);
        Integer num = this.o;
        int iHashCode6 = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.p;
        return Integer.hashCode(this.t) + ll7.e(dl4.d(ll7.g(this.q, (iHashCode6 + (num2 != null ? num2.hashCode() : 0)) * 31, 31), this.r, 31), 31, this.s);
    }

    public final String toString() {
        StringBuilder sbQ = rz1.q(this.a, "Anime(id=", ", name=", this.b, ", nameAlternative=");
        rz1.z(sbQ, this.c, ", banner=", this.d, ", poster=");
        rz1.z(sbQ, this.e, ", overview=", this.f, ", aired=");
        sbQ.append(this.g);
        sbQ.append(", type=");
        sbQ.append(this.h);
        sbQ.append(", status=");
        sbQ.append(this.i);
        sbQ.append(", genres=");
        sbQ.append(this.j);
        sbQ.append(", rating=");
        sbQ.append(this.k);
        sbQ.append(", voteAverage=");
        sbQ.append(this.l);
        sbQ.append(", season=");
        sbQ.append(this.m);
        sbQ.append(", broadcast=");
        sbQ.append(this.n);
        sbQ.append(", prequel=");
        sbQ.append(this.o);
        sbQ.append(", sequel=");
        sbQ.append(this.p);
        sbQ.append(", relatedIds=");
        sbQ.append(this.q);
        sbQ.append(", views=");
        sbQ.append(this.r);
        sbQ.append(", updatedAt=");
        sbQ.append(this.s);
        sbQ.append(", episodeCount=");
        sbQ.append(this.t);
        sbQ.append(")");
        return sbQ.toString();
    }

    public /* synthetic */ n60(int i, String str, String str2, String str3, String str4, String str5, String str6, f90 f90Var, e90 e90Var, List list, String str7, double d, String str8, int i2, Integer num, Integer num2, List list2, long j, String str9, int i3, int i4) {
        this(i, str, str2, str3, str4, str5, str6, f90Var, e90Var, list, str7, d, str8, i2, num, num2, list2, j, (i3 & 262144) != 0 ? "" : str9, 0);
    }
}
