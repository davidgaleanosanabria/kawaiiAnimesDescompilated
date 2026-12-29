package defpackage;

import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.UnityAdsLoadOptions;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class d9 {
    public hl2 a;
    public final qd1 b;
    public final String c;
    public qd1 d;
    public boolean e;
    public String f;
    public k9 g;
    public String h;
    public final UnityAdsLoadOptions i;
    public final boolean j;
    public final o53 k;
    public final i37 l;
    public final i37 m;
    public ShowConfiguration n;
    public WeakReference o;
    public final bk0 p;
    public pa q;
    public boolean r;

    public d9(hl2 hl2Var, qd1 qd1Var, String str, qd1 qd1Var2, UnityAdsLoadOptions unityAdsLoadOptions, boolean z, o53 o53Var, int i) {
        b1a b1aVarA = zzc.a(null);
        b1a b1aVarA2 = zzc.a(e9.D);
        bk0 bk0Var = new bk0();
        qd1Var.getClass();
        str.getClass();
        unityAdsLoadOptions.getClass();
        o53Var.getClass();
        this.a = hl2Var;
        this.b = qd1Var;
        this.c = str;
        this.d = qd1Var2;
        this.e = false;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = unityAdsLoadOptions;
        this.j = z;
        this.k = o53Var;
        this.l = b1aVarA;
        this.m = b1aVarA2;
        this.n = null;
        this.o = null;
        this.p = bk0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d9) {
            d9 d9Var = (d9) obj;
            return vc5.c(this.a, d9Var.a) && vc5.c(this.b, d9Var.b) && vc5.c(this.c, d9Var.c) && this.d.equals(d9Var.d) && this.e == d9Var.e && vc5.c(this.f, d9Var.f) && vc5.c(this.g, d9Var.g) && vc5.c(this.h, d9Var.h) && vc5.c(this.i, d9Var.i) && this.j == d9Var.j && this.k == d9Var.k && this.l.equals(d9Var.l) && this.m.equals(d9Var.m) && vc5.c(this.n, d9Var.n) && vc5.c(this.o, d9Var.o) && this.p == d9Var.p;
        }
        return false;
    }

    public final int hashCode() {
        int iE = rz1.e((this.d.hashCode() + ll7.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c)) * 31, 31, this.e);
        String str = this.f;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        k9 k9Var = this.g;
        int iHashCode2 = (iHashCode + (k9Var == null ? 0 : k9Var.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode3 = (this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + rz1.e((this.i.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.j)) * 31)) * 31)) * 961;
        ShowConfiguration showConfiguration = this.n;
        int iHashCode4 = (iHashCode3 + (showConfiguration == null ? 0 : showConfiguration.hashCode())) * 31;
        WeakReference weakReference = this.o;
        return this.p.hashCode() + ((((iHashCode4 + (weakReference == null ? 0 : weakReference.hashCode())) * 31) + 0) * 31);
    }

    public final String toString() {
        return "AdObject(adScope=" + this.a + ", opportunityId=" + this.b + ", placementId=" + this.c + ", trackingToken=" + this.d + ", isOfferwallAd=" + this.e + ", offerwallPlacementName=" + this.f + ", adPlayer=" + this.g + ", playerServerId=" + this.h + ", loadOptions=" + this.i + ", isHeaderBidding=" + this.j + ", adType=" + this.k + ", ttl=" + this.l + ", state=" + this.m + ", loadConfiguration=null, showConfiguration=" + this.n + ", activity=" + this.o + ", adRefreshState=" + ((Object) null) + ", assetCacheTracker=" + this.p + ')';
    }
}
