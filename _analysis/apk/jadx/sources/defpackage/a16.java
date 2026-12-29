package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a16 implements hn6 {
    public final c16 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final hn6 e;
    public final float f;
    public final boolean g;
    public final hl2 h;
    public final q03 i;
    public final int j;
    public final vd4 k;
    public final vd4 l;
    public final int m;
    public final c46 n;
    public final e16 o;
    public final List p;
    public final int q;
    public final int r;
    public final int s;
    public final boolean t;
    public final sl7 u;
    public final int v;
    public final int w;

    public a16(c16 c16Var, int i, boolean z, float f, hn6 hn6Var, float f2, boolean z2, hl2 hl2Var, q03 q03Var, int i2, vd4 vd4Var, vd4 vd4Var2, int i3, c46 c46Var, e16 e16Var, List list, int i4, int i5, int i6, boolean z3, sl7 sl7Var, int i7, int i8) {
        this.a = c16Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = hn6Var;
        this.f = f2;
        this.g = z2;
        this.h = hl2Var;
        this.i = q03Var;
        this.j = i2;
        this.k = vd4Var;
        this.l = vd4Var2;
        this.m = i3;
        this.n = c46Var;
        this.o = e16Var;
        this.p = list;
        this.q = i4;
        this.r = i5;
        this.s = i6;
        this.t = z3;
        this.u = sl7Var;
        this.v = i7;
        this.w = i8;
    }

    @Override // defpackage.hn6
    public final int a() {
        return this.e.a();
    }

    @Override // defpackage.hn6
    public final int b() {
        return this.e.b();
    }

    @Override // defpackage.hn6
    public final Map c() {
        return this.e.c();
    }

    @Override // defpackage.hn6
    public final void d() {
        this.e.d();
    }

    @Override // defpackage.hn6
    public final vd4 e() {
        return this.e.e();
    }

    @Override // defpackage.hn6
    public final ge4 f() {
        return this.e.f();
    }

    @Override // defpackage.hn6
    public final vd4 g() {
        return this.e.g();
    }

    public final a16 h(int i, boolean z) {
        c16 c16Var;
        int i2;
        int i3;
        if (this.g) {
            return null;
        }
        List list = this.p;
        if (list.isEmpty() || (c16Var = this.a) == null) {
            return null;
        }
        int i4 = c16Var.h;
        int i5 = this.b - i;
        if (i5 < 0 || i5 >= i4) {
            return null;
        }
        b16 b16Var = (b16) e02.s0(list);
        b16 b16Var2 = (b16) e02.B0(list);
        if (b16Var.w || b16Var2.w) {
            return null;
        }
        int i6 = this.r;
        int i7 = this.q;
        sl7 sl7Var = this.u;
        if (i < 0) {
            if (Math.min((b16Var.k() + j16.a(b16Var, sl7Var)) - i7, (b16Var2.k() + j16.a(b16Var2, sl7Var)) - i6) <= (-i)) {
                return null;
            }
        } else if (Math.min(i7 - j16.a(b16Var, sl7Var), i6 - j16.a(b16Var2, sl7Var)) <= i) {
            return null;
        }
        int size = list.size();
        int i8 = 0;
        while (i8 < size) {
            b16 b16Var3 = (b16) list.get(i8);
            boolean z2 = b16Var3.c;
            if (b16Var3.w) {
                i5 = i5;
            } else {
                long j = b16Var3.t;
                if (z2) {
                    i2 = (int) (j >> 32);
                    i3 = ((int) (j & 4294967295L)) + i;
                } else {
                    i2 = ((int) (j >> 32)) + i;
                    i3 = (int) (j & 4294967295L);
                }
                b16Var3.t = (((long) i2) << 32) | (((long) i3) & 4294967295L);
                if (z) {
                    int size2 = b16Var3.g.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        b16Var3.j.a(i9, b16Var3.b);
                    }
                }
            }
            i8++;
            i5 = i5;
        }
        return new a16(this.a, i5, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, list, this.q, this.r, this.s, this.t, sl7Var, this.v, this.w);
    }

    public final long i() {
        hn6 hn6Var = this.e;
        return (((long) hn6Var.b()) << 32) | (((long) hn6Var.a()) & 4294967295L);
    }
}
