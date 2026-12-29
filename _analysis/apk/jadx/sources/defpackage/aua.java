package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class aua {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final tr8 i;
    public final tr8 j;
    public final tr8 k;
    public final tr8 l;
    public final tr8 m;
    public final int n;
    public final int o;
    public final tr8 p;
    public final yta q;
    public final tr8 r;
    public final tr8 s;
    public final boolean t;
    public final boolean u;
    public final yr8 v;
    public final k45 w;

    static {
        new aua(new zta());
        String str = iib.a;
    }

    public aua(zta ztaVar) {
        this.a = ztaVar.a;
        this.b = ztaVar.b;
        this.c = ztaVar.c;
        this.d = ztaVar.d;
        this.e = ztaVar.e;
        this.f = ztaVar.f;
        this.g = ztaVar.g;
        this.h = ztaVar.h;
        this.i = ztaVar.i;
        this.j = ztaVar.j;
        this.k = ztaVar.k;
        this.l = ztaVar.l;
        this.n = ztaVar.n;
        this.m = ztaVar.m;
        this.o = ztaVar.o;
        this.p = ztaVar.p;
        this.q = ztaVar.q;
        this.r = ztaVar.r;
        this.t = ztaVar.s;
        this.s = ztaVar.t;
        this.u = ztaVar.u;
        this.v = yr8.b(ztaVar.v);
        this.w = k45.w(ztaVar.w);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        aua auaVar = (aua) obj;
        if (this.a == auaVar.a && this.b == auaVar.b && this.c == auaVar.c && this.d == auaVar.d && this.h == auaVar.h && this.e == auaVar.e && this.f == auaVar.f && this.g == auaVar.g && this.i.equals(auaVar.i) && this.j.equals(auaVar.j) && this.k.equals(auaVar.k) && this.l.equals(auaVar.l) && this.n == auaVar.n && this.m.equals(auaVar.m) && this.o == auaVar.o && this.p.equals(auaVar.p) && this.q.equals(auaVar.q) && this.s.equals(auaVar.s) && this.r.equals(auaVar.r) && this.t == auaVar.t && this.u == auaVar.u) {
            return qh8.o(auaVar.v, this.v) && this.w.equals(auaVar.w);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.p.hashCode() + ((((this.m.hashCode() + ((((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 28629151) + (this.h ? 1 : 0)) * 31) + this.e) * 31) + this.f) * 31) + (this.g ? 1 : 0)) * 31)) * 31)) * 31)) * 961)) * 961) + this.n) * 31)) * 31) + this.o) * 31)) * 31;
        this.q.getClass();
        return this.w.hashCode() + ((this.v.hashCode() + ((((this.s.hashCode() + ((((this.r.hashCode() + ((iHashCode + 29791) * 961)) * 961) + (this.t ? 1 : 0)) * 31)) * 28629151) + (this.u ? 1 : 0)) * 31)) * 31);
    }
}
