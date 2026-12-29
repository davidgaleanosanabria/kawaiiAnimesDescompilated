package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ay5 {
    public final int a;
    public final Set b;
    public final boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final List h;
    public final p70 i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final String n;
    public final boolean o;
    public final boolean p;
    public final int q;
    public final boolean r;
    public final String s;

    public ay5(int i, Set set, boolean z, String str, String str2, String str3, int i2, List list, p70 p70Var, boolean z2, boolean z3, boolean z4, boolean z5, String str4, boolean z6, boolean z7, int i3, boolean z8, String str5) {
        this.a = i;
        this.b = set;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = i2;
        this.h = list;
        this.i = p70Var;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        this.m = z5;
        this.n = str4;
        this.o = z6;
        this.p = z7;
        this.q = i3;
        this.r = z8;
        this.s = str5;
    }

    public static ay5 a(ay5 ay5Var, String str, String str2, String str3, List list, p70 p70Var, boolean z, boolean z2, boolean z3, boolean z4, String str4, boolean z5, boolean z6, int i, boolean z7, String str5, int i2) {
        int i3 = ay5Var.a;
        ay5Var.getClass();
        ay5Var.getClass();
        ay5Var.getClass();
        ay5Var.getClass();
        Set set = ay5Var.b;
        boolean z8 = (i2 & 64) != 0 ? ay5Var.c : false;
        String str6 = (i2 & 128) != 0 ? ay5Var.d : str;
        String str7 = (i2 & 256) != 0 ? ay5Var.e : str2;
        String str8 = (i2 & 512) != 0 ? ay5Var.f : str3;
        int i4 = ay5Var.g;
        List list2 = (i2 & 2048) != 0 ? ay5Var.h : list;
        p70 p70Var2 = (i2 & 4096) != 0 ? ay5Var.i : p70Var;
        boolean z9 = (i2 & 8192) != 0 ? ay5Var.j : z;
        boolean z10 = (i2 & c91.BATCH_SIZE) != 0 ? ay5Var.k : z2;
        boolean z11 = (32768 & i2) != 0 ? ay5Var.l : z3;
        boolean z12 = (65536 & i2) != 0 ? ay5Var.m : z4;
        String str9 = (131072 & i2) != 0 ? ay5Var.n : str4;
        boolean z13 = (i2 & 262144) != 0 ? ay5Var.o : z5;
        boolean z14 = (i2 & 524288) != 0 ? ay5Var.p : z6;
        int i5 = (i2 & 1048576) != 0 ? ay5Var.q : i;
        boolean z15 = (i2 & 2097152) != 0 ? ay5Var.r : z7;
        String str10 = (i2 & 4194304) != 0 ? ay5Var.s : str5;
        ay5Var.getClass();
        return new ay5(i3, set, z8, str6, str7, str8, i4, list2, p70Var2, z9, z10, z11, z12, str9, z13, z14, i5, z15, str10);
    }

    public final boolean b() {
        return this.j || this.p || this.m;
    }

    public final boolean c() {
        return (this.l || this.k || this.j || this.m) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay5)) {
            return false;
        }
        ay5 ay5Var = (ay5) obj;
        return this.a == ay5Var.a && this.b.equals(ay5Var.b) && this.c == ay5Var.c && vc5.c(this.d, ay5Var.d) && vc5.c(this.e, ay5Var.e) && vc5.c(this.f, ay5Var.f) && this.g == ay5Var.g && this.h.equals(ay5Var.h) && this.i == ay5Var.i && this.j == ay5Var.j && this.k == ay5Var.k && this.l == ay5Var.l && this.m == ay5Var.m && vc5.c(this.n, ay5Var.n) && this.o == ay5Var.o && this.p == ay5Var.p && this.q == ay5Var.q && this.r == ay5Var.r && vc5.c(this.s, ay5Var.s);
    }

    public final int hashCode() {
        int iE = rz1.e((this.b.hashCode() + (Integer.hashCode(this.a) * 28629151)) * 31, 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iG = ll7.g(this.h, rz1.d(this.g, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31);
        p70 p70Var = this.i;
        int iE2 = rz1.e(rz1.e(rz1.e(rz1.e((iG + (p70Var == null ? 0 : p70Var.hashCode())) * 31, 31, this.j), 31, this.k), 31, this.l), 31, this.m);
        String str4 = this.n;
        int iE3 = rz1.e(rz1.d(this.q, rz1.e(rz1.e((iE2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.o), 31, this.p), 31), 31, this.r);
        String str5 = this.s;
        return iE3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LanguageUiState(animeId=");
        sb.append(this.a);
        sb.append(", previousEpisode=null, nextEpisode=null, resumePositionMs=0, resumeDurationMs=0, downloadedLanguages=");
        sb.append(this.b);
        sb.append(", isLoading=");
        sb.append(this.c);
        sb.append(", animeName=");
        sb.append(this.d);
        sb.append(", animePoster=");
        rz1.z(sb, this.e, ", animeBanner=", this.f, ", episodeNumber=");
        sb.append(this.g);
        sb.append(", availableLanguages=");
        sb.append(this.h);
        sb.append(", preferredLanguage=");
        sb.append(this.i);
        sb.append(", isPremium=");
        sb.append(this.j);
        sb.append(", isPremiumAccount=");
        ll7.u(sb, this.k, ", isSessionLoading=", this.l, ", isChristmasGiftActive=");
        sb.append(this.m);
        sb.append(", downloadMessage=");
        sb.append(this.n);
        sb.append(", adRewarded=");
        ll7.u(sb, this.o, ", pointUnlocked=", this.p, ", pointKawaii=");
        sb.append(this.q);
        sb.append(", isSpendingPoint=");
        sb.append(this.r);
        sb.append(", spendMessage=");
        return rz1.o(sb, this.s, ")");
    }
}
