package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hx7 {
    public static final pr6 u = new pr6(new Object());
    public final qna a;
    public final pr6 b;
    public final long c;
    public final long d;
    public final int e;
    public final ou3 f;
    public final boolean g;
    public final uta h;
    public final cua i;
    public final List j;
    public final pr6 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final ix7 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public hx7(qna qnaVar, pr6 pr6Var, long j, long j2, int i, ou3 ou3Var, boolean z, uta utaVar, cua cuaVar, List list, pr6 pr6Var2, boolean z2, int i2, int i3, ix7 ix7Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = qnaVar;
        this.b = pr6Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = ou3Var;
        this.g = z;
        this.h = utaVar;
        this.i = cuaVar;
        this.j = list;
        this.k = pr6Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = ix7Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static hx7 k(cua cuaVar) {
        nna nnaVar = qna.a;
        uta utaVar = uta.d;
        a45 a45Var = g45.E;
        tr8 tr8Var = tr8.H;
        ix7 ix7Var = ix7.d;
        pr6 pr6Var = u;
        return new hx7(nnaVar, pr6Var, -9223372036854775807L, 0L, 1, null, false, utaVar, cuaVar, tr8Var, pr6Var, false, 1, 0, ix7Var, 0L, 0L, 0L, 0L, false);
    }

    public final hx7 a() {
        return new hx7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final hx7 b(boolean z) {
        return new hx7(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hx7 c(pr6 pr6Var) {
        return new hx7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, pr6Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hx7 d(pr6 pr6Var, long j, long j2, long j3, long j4, uta utaVar, cua cuaVar, List list) {
        return new hx7(this.a, pr6Var, j2, j3, this.e, this.f, this.g, utaVar, cuaVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final hx7 e(int i, int i2, boolean z) {
        return new hx7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hx7 f(ou3 ou3Var) {
        return new hx7(this.a, this.b, this.c, this.d, this.e, ou3Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hx7 g(ix7 ix7Var) {
        return new hx7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, ix7Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final hx7 h(int i) {
        return new hx7(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hx7 i(boolean z) {
        return new hx7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final hx7 j(qna qnaVar) {
        return new hx7(qnaVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return iib.M(iib.a0(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean m() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
