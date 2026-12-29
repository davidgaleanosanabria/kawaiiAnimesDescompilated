package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wf4 extends se2 {
    public long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final a37 e;
    public final sp7 f;
    public final /* synthetic */ yf4 g;

    public wf4(yf4 yf4Var, long j, boolean z, boolean z2, m0a m0aVar) {
        this.g = yf4Var;
        this.a = j;
        this.b = z;
        this.c = z2;
        a37 a37Var = z59.a;
        this.e = new a37();
        this.f = new sp7(ps7.G, bg7.G);
    }

    @Override // defpackage.se2
    public final void a(ze2 ze2Var, ge4 ge4Var) {
        this.g.b.a(ze2Var, ge4Var);
    }

    @Override // defpackage.se2
    public final a37 b(ze2 ze2Var, jo9 jo9Var, ge4 ge4Var) {
        return this.g.b.b(ze2Var, jo9Var, ge4Var);
    }

    @Override // defpackage.se2
    public final void c(fz6 fz6Var) {
        this.g.b.c(fz6Var);
    }

    @Override // defpackage.se2
    public final void d() {
        this.g.A--;
    }

    @Override // defpackage.se2
    public final boolean e() {
        return this.g.b.e();
    }

    @Override // defpackage.se2
    public final boolean f() {
        return this.b;
    }

    @Override // defpackage.se2
    public final boolean g() {
        return this.c;
    }

    @Override // defpackage.se2
    public final long h() {
        return this.a;
    }

    @Override // defpackage.se2
    public final re2 i() {
        return this.g.h;
    }

    @Override // defpackage.se2
    public final ps7 j() {
        return (ps7) this.f.getValue();
    }

    @Override // defpackage.se2
    public final xk2 k() {
        return this.g.b.k();
    }

    @Override // defpackage.se2
    public final boolean l() {
        return this.g.b.l();
    }

    @Override // defpackage.se2
    public final void m(fz6 fz6Var) {
        this.g.b.m(fz6Var);
    }

    @Override // defpackage.se2
    public final void n(ze2 ze2Var) {
        yf4 yf4Var = this.g;
        se2 se2Var = yf4Var.b;
        se2Var.n(yf4Var.h);
        se2Var.n(ze2Var);
    }

    @Override // defpackage.se2
    public final void o(fz6 fz6Var, ez6 ez6Var, ei0 ei0Var) {
        this.g.b.o(fz6Var, ez6Var, ei0Var);
    }

    @Override // defpackage.se2
    public final ez6 p(fz6 fz6Var) {
        return this.g.b.p(fz6Var);
    }

    @Override // defpackage.se2
    public final a37 q(ze2 ze2Var, jo9 jo9Var, a37 a37Var) {
        return this.g.b.q(ze2Var, jo9Var, a37Var);
    }

    @Override // defpackage.se2
    public final void r(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.se2
    public final void s(yf4 yf4Var) {
        this.e.a(yf4Var);
    }

    @Override // defpackage.se2
    public final void t(yn8 yn8Var) {
        this.g.b.t(yn8Var);
    }

    @Override // defpackage.se2
    public final void u(ze2 ze2Var) {
        this.g.b.u(ze2Var);
    }

    @Override // defpackage.se2
    public final sj1 v(sd4 sd4Var) {
        return this.g.b.v(sd4Var);
    }

    @Override // defpackage.se2
    public final void w() {
        this.g.A++;
    }

    @Override // defpackage.se2
    public final void x(yf4 yf4Var) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                yf4Var.getClass();
                set.remove(yf4Var.D());
            }
        }
        if (yf4Var != null) {
            this.e.l(yf4Var);
        }
    }

    @Override // defpackage.se2
    public final void y(ze2 ze2Var) {
        this.g.b.y(ze2Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void z() {
        a37 a37Var = this.e;
        if (a37Var.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = a37Var.b;
                long[] jArr = a37Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    yf4 yf4Var = (yf4) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(yf4Var.D());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            a37Var.b();
        }
    }
}
