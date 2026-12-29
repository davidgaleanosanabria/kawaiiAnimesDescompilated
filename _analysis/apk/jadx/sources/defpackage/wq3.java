package defpackage;

import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wq3 {
    public static final int y = WatchProgress.$stable;
    public final boolean a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;
    public final boolean f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final Map k;
    public final Set l;
    public final WatchProgress m;
    public final boolean n;
    public final boolean o;
    public final p70 p;
    public final List q;
    public final int r;
    public final boolean s;
    public final String t;
    public final List u;
    public final String v;
    public final boolean w;
    public final String x;

    public wq3(boolean z, String str, String str2, List list, List list2, boolean z2, int i, int i2, int i3, String str3, Map map, Set set, WatchProgress watchProgress, boolean z3, boolean z4, p70 p70Var, List list3, int i4, boolean z5, String str4, List list4, String str5, boolean z6, String str6) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = list2;
        this.f = z2;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = str3;
        this.k = map;
        this.l = set;
        this.m = watchProgress;
        this.n = z3;
        this.o = z4;
        this.p = p70Var;
        this.q = list3;
        this.r = i4;
        this.s = z5;
        this.t = str4;
        this.u = list4;
        this.v = str5;
        this.w = z6;
        this.x = str6;
    }

    public static wq3 a(wq3 wq3Var, boolean z, String str, String str2, List list, List list2, boolean z2, int i, int i2, int i3, String str3, LinkedHashMap linkedHashMap, Set set, WatchProgress watchProgress, boolean z3, boolean z4, p70 p70Var, List list3, int i4, boolean z5, String str4, List list4, String str5, boolean z6, String str6, int i5) {
        boolean z7 = (i5 & 1) != 0 ? wq3Var.a : z;
        if ((i5 & 2) != 0) {
            wq3Var.getClass();
        }
        String str7 = (i5 & 4) != 0 ? wq3Var.b : str;
        String str8 = (i5 & 8) != 0 ? wq3Var.c : str2;
        List list5 = (i5 & 16) != 0 ? wq3Var.d : list;
        List list6 = (i5 & 32) != 0 ? wq3Var.e : list2;
        boolean z8 = (i5 & 64) != 0 ? wq3Var.f : z2;
        int i6 = (i5 & 128) != 0 ? wq3Var.g : i;
        int i7 = (i5 & 256) != 0 ? wq3Var.h : i2;
        int i8 = (i5 & 512) != 0 ? wq3Var.i : i3;
        String str9 = (i5 & 1024) != 0 ? wq3Var.j : str3;
        Map map = (i5 & 2048) != 0 ? wq3Var.k : linkedHashMap;
        Set set2 = (i5 & 4096) != 0 ? wq3Var.l : set;
        WatchProgress watchProgress2 = (i5 & 8192) != 0 ? wq3Var.m : watchProgress;
        boolean z9 = (i5 & c91.BATCH_SIZE) != 0 ? wq3Var.n : z3;
        boolean z10 = (i5 & 32768) != 0 ? wq3Var.o : z4;
        p70 p70Var2 = (i5 & 65536) != 0 ? wq3Var.p : p70Var;
        List list7 = (i5 & 131072) != 0 ? wq3Var.q : list3;
        int i9 = (i5 & 262144) != 0 ? wq3Var.r : i4;
        boolean z11 = (i5 & 524288) != 0 ? wq3Var.s : z5;
        String str10 = (i5 & 1048576) != 0 ? wq3Var.t : str4;
        List list8 = (i5 & 2097152) != 0 ? wq3Var.u : list4;
        String str11 = (i5 & 4194304) != 0 ? wq3Var.v : str5;
        boolean z12 = (i5 & 8388608) != 0 ? wq3Var.w : z6;
        String str12 = (i5 & 16777216) != 0 ? wq3Var.x : str6;
        wq3Var.getClass();
        list5.getClass();
        list6.getClass();
        return new wq3(z7, str7, str8, list5, list6, z8, i6, i7, i8, str9, map, set2, watchProgress2, z9, z10, p70Var2, list7, i9, z11, str10, list8, str11, z12, str12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        if (r3 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.zp3 b() {
        /*
            r6 = this;
            com.darkdeveloper.kawaiianimes.domain.model.WatchProgress r0 = r6.m
            r1 = 0
            if (r0 == 0) goto L45
            java.util.List r6 = r6.d
            java.util.Iterator r2 = r6.iterator()
        Lb:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r2.next()
            r4 = r3
            bp3 r4 = (defpackage.bp3) r4
            int r4 = r4.a
            int r5 = r0.getEpisodeId()
            if (r4 != r5) goto Lb
            goto L22
        L21:
            r3 = r1
        L22:
            bp3 r3 = (defpackage.bp3) r3
            if (r3 != 0) goto L46
            java.util.Iterator r2 = r6.iterator()
        L2a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L40
            java.lang.Object r3 = r2.next()
            r4 = r3
            bp3 r4 = (defpackage.bp3) r4
            int r4 = r4.b
            int r5 = r0.getEpisodeNumber()
            if (r4 != r5) goto L2a
            goto L41
        L40:
            r3 = r1
        L41:
            bp3 r3 = (defpackage.bp3) r3
            if (r3 != 0) goto L46
        L45:
            return r1
        L46:
            int r2 = r3.b
            boolean r0 = r0.getCompleted()
            if (r0 != 0) goto L5a
            zp3 r6 = new zp3
            java.lang.String r0 = "Continuar capítulo "
            java.lang.String r0 = defpackage.dl4.g(r2, r0)
            r6.<init>(r3, r0)
            return r6
        L5a:
            rj0 r0 = new rj0
            r4 = 1
            r0.<init>(r6, r4)
            ff2 r6 = new ff2
            r4 = 17
            r6.<init>(r3, r4)
            n14 r6 = defpackage.cf9.Q(r0, r6)
            m14 r0 = new m14
            r0.<init>(r6)
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L98
            java.lang.Object r1 = r0.next()
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L98
            r6 = r1
            bp3 r6 = (defpackage.bp3) r6
            int r6 = r6.b
        L85:
            java.lang.Object r4 = r0.next()
            r5 = r4
            bp3 r5 = (defpackage.bp3) r5
            int r5 = r5.b
            if (r6 <= r5) goto L92
            r1 = r4
            r6 = r5
        L92:
            boolean r4 = r0.hasNext()
            if (r4 != 0) goto L85
        L98:
            bp3 r1 = (defpackage.bp3) r1
            if (r1 == 0) goto Laa
            zp3 r6 = new zp3
            int r0 = r1.b
            java.lang.String r2 = "Ver siguiente capítulo "
            java.lang.String r0 = defpackage.dl4.g(r0, r2)
            r6.<init>(r1, r0)
            return r6
        Laa:
            zp3 r6 = new zp3
            java.lang.String r0 = "Capítulo "
            java.lang.String r1 = " completado"
            java.lang.String r0 = defpackage.dl4.h(r2, r0, r1)
            r6.<init>(r3, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq3.b():zp3");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wq3)) {
            return false;
        }
        wq3 wq3Var = (wq3) obj;
        return this.a == wq3Var.a && vc5.c(this.b, wq3Var.b) && vc5.c(this.c, wq3Var.c) && this.d.equals(wq3Var.d) && this.e.equals(wq3Var.e) && this.f == wq3Var.f && this.g == wq3Var.g && this.h == wq3Var.h && this.i == wq3Var.i && this.j.equals(wq3Var.j) && this.k.equals(wq3Var.k) && this.l.equals(wq3Var.l) && vc5.c(this.m, wq3Var.m) && this.n == wq3Var.n && this.o == wq3Var.o && this.p == wq3Var.p && this.q.equals(wq3Var.q) && this.r == wq3Var.r && this.s == wq3Var.s && this.t.equals(wq3Var.t) && this.u.equals(wq3Var.u) && vc5.c(this.v, wq3Var.v) && this.w == wq3Var.w && vc5.c(this.x, wq3Var.x);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 961;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (this.l.hashCode() + ((this.k.hashCode() + ll7.e(rz1.d(this.i, rz1.d(this.h, rz1.d(this.g, rz1.e(ll7.g(this.e, ll7.g(this.d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31, this.f), 31), 31), 31), 31, this.j)) * 31)) * 31;
        WatchProgress watchProgress = this.m;
        int iE = rz1.e(rz1.e((iHashCode3 + (watchProgress == null ? 0 : watchProgress.hashCode())) * 31, 31, this.n), 31, this.o);
        p70 p70Var = this.p;
        int iG = ll7.g(this.u, ll7.e(rz1.e(rz1.d(this.r, ll7.g(this.q, (iE + (p70Var == null ? 0 : p70Var.hashCode())) * 31, 31), 31), 31, this.s), 31, this.t), 31);
        String str3 = this.v;
        int iE2 = rz1.e((iG + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.w);
        String str4 = this.x;
        return iE2 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodesUiState(isLoading=");
        sb.append(this.a);
        sb.append(", error=null, animeName=");
        sb.append(this.b);
        sb.append(", animePoster=");
        sb.append(this.c);
        sb.append(", allEpisodes=");
        sb.append(this.d);
        sb.append(", filteredEpisodes=");
        sb.append(this.e);
        sb.append(", isSortAsc=");
        sb.append(this.f);
        sb.append(", pageSize=");
        rz1.y(sb, this.g, ", currentPage=", this.h, ", totalPages=");
        hb6.w(sb, this.i, ", episodeSearchQuery=", this.j, ", episodeLanguages=");
        sb.append(this.k);
        sb.append(", viewedEpisodeIds=");
        sb.append(this.l);
        sb.append(", lastProgress=");
        sb.append(this.m);
        sb.append(", isPremium=");
        sb.append(this.n);
        sb.append(", showBulkDownload=");
        sb.append(this.o);
        sb.append(", selectedDownloadLanguage=");
        sb.append(this.p);
        sb.append(", downloadRanges=");
        sb.append(this.q);
        sb.append(", selectedDownloadRange=");
        sb.append(this.r);
        sb.append(", isCustomDownloadRange=");
        sb.append(this.s);
        sb.append(", customDownloadRangeText=");
        sb.append(this.t);
        sb.append(", customDownloadEpisodes=");
        sb.append(this.u);
        sb.append(", customDownloadRangeError=");
        sb.append(this.v);
        sb.append(", isQueueingDownloads=");
        sb.append(this.w);
        sb.append(", downloadMessage=");
        sb.append(this.x);
        sb.append(")");
        return sb.toString();
    }
}
