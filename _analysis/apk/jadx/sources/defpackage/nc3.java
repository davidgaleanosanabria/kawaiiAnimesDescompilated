package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nc3 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final int j;
    public final mc3 k;
    public final float l;
    public final long m;
    public final long n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;

    public nc3(String str, int i, int i2, String str2, String str3, int i3, int i4, int i5, String str4, int i6, mc3 mc3Var, float f, long j, long j2, String str5, String str6, String str7, String str8, String str9) {
        hb6.v(str, str2, str4);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = str4;
        this.j = i6;
        this.k = mc3Var;
        this.l = f;
        this.m = j;
        this.n = j2;
        this.o = str5;
        this.p = str6;
        this.q = str7;
        this.r = str8;
        this.s = str9;
    }

    public final String a() {
        int i = this.h;
        if (i == 0) {
            return "SUB";
        }
        if (i != 1) {
            return i != 2 ? "?" : "CAS";
        }
        return "LAT";
    }

    public final int b() {
        return (int) (this.l * 100.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nc3)) {
            return false;
        }
        nc3 nc3Var = (nc3) obj;
        return vc5.c(this.a, nc3Var.a) && this.b == nc3Var.b && this.c == nc3Var.c && vc5.c(this.d, nc3Var.d) && vc5.c(this.e, nc3Var.e) && this.f == nc3Var.f && this.g == nc3Var.g && this.h == nc3Var.h && vc5.c(this.i, nc3Var.i) && this.j == nc3Var.j && this.k == nc3Var.k && Float.compare(this.l, nc3Var.l) == 0 && this.m == nc3Var.m && this.n == nc3Var.n && vc5.c(this.o, nc3Var.o) && vc5.c(this.p, nc3Var.p) && vc5.c(this.q, nc3Var.q) && vc5.c(this.r, nc3Var.r) && vc5.c(this.s, nc3Var.s);
    }

    public final int hashCode() {
        int iE = ll7.e(rz1.d(this.c, rz1.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
        String str = this.e;
        int iD = dl4.d(dl4.d(rz1.c(this.l, (this.k.hashCode() + rz1.d(this.j, ll7.e(rz1.d(this.h, rz1.d(this.g, rz1.d(this.f, (iE + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31, this.i), 31)) * 31, 31), this.m, 31), this.n, 31);
        String str2 = this.o;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.p;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.q;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.r;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.s;
        return iHashCode4 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadedEpisode(id=");
        sb.append(this.a);
        sb.append(", ownerUserId=");
        sb.append(this.b);
        sb.append(", animeId=");
        hb6.w(sb, this.c, ", animeName=", this.d, ", animePoster=");
        sb.append(this.e);
        sb.append(", episodeNumber=");
        sb.append(this.f);
        sb.append(", episodeId=");
        rz1.y(sb, this.g, ", language=", this.h, ", serverName=");
        sb.append(this.i);
        sb.append(", playerId=");
        sb.append(this.j);
        sb.append(", downloadStatus=");
        sb.append(this.k);
        sb.append(", downloadProgress=");
        sb.append(this.l);
        sb.append(", totalBytes=");
        sb.append(this.m);
        ll7.t(sb, ", downloadedBytes=", this.n, ", localPath=");
        rz1.z(sb, this.o, ", streamUrl=", this.p, ", createdAt=");
        rz1.z(sb, this.q, ", completedAt=", this.r, ", lastError=");
        return rz1.o(sb, this.s, ")");
    }
}
