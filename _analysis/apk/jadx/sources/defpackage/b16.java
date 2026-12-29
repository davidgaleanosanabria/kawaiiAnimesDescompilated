package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b16 implements v36 {
    public final int a;
    public final Object b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final ny5 f;
    public final List g;
    public final long h;
    public final Object i;
    public final uc0 j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public int r = Integer.MIN_VALUE;
    public final long s;
    public long t;
    public int u;
    public int v;
    public boolean w;

    public b16(int i, Object obj, boolean z, int i2, int i3, boolean z2, ny5 ny5Var, int i4, int i5, List list, long j, Object obj2, uc0 uc0Var, long j2, int i6, int i7) {
        long j3;
        this.a = i;
        this.b = obj;
        this.c = z;
        this.d = i2;
        this.e = z2;
        this.f = ny5Var;
        this.g = list;
        this.h = j;
        this.i = obj2;
        this.j = uc0Var;
        this.k = i6;
        this.l = i7;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            fu7 fu7Var = (fu7) list.get(i8);
            iMax = Math.max(iMax, this.c ? fu7Var.E : fu7Var.D);
        }
        this.m = iMax;
        if (this.c) {
            this.q = i3;
            this.o = iMax;
            int i9 = this.d;
            this.n = i9;
            this.p = 0;
            j3 = (((long) i9) << 32) | (((long) iMax) & 4294967295L);
        } else {
            this.q = 0;
            int i10 = this.d;
            this.o = i10;
            this.n = iMax;
            this.p = i3;
            j3 = (((long) i10) & 4294967295L) | (((long) iMax) << 32);
        }
        this.s = j3;
        this.t = 0L;
        this.u = -1;
        this.v = -1;
    }

    @Override // defpackage.v36
    public final int a() {
        return this.p;
    }

    @Override // defpackage.v36
    public final int b() {
        return this.l;
    }

    @Override // defpackage.v36
    public final int c() {
        return this.o;
    }

    @Override // defpackage.v36
    public final List d() {
        return this.g;
    }

    @Override // defpackage.v36
    public final int e() {
        return this.q;
    }

    @Override // defpackage.v36
    public final long f(int i) {
        return this.t;
    }

    @Override // defpackage.v36
    public final int g() {
        return this.k;
    }

    @Override // defpackage.v36
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.v36
    public final Object getKey() {
        return this.b;
    }

    @Override // defpackage.v36
    public final int h() {
        return this.n;
    }

    @Override // defpackage.v36
    public final void i() {
        this.w = true;
    }

    @Override // defpackage.v36
    public final void j(int i, int i2, int i3, int i4) {
        m(i, i2, i3, i4, -1, -1);
    }

    public final int k() {
        int i;
        int i2;
        if (this.c) {
            i = this.o;
            i2 = this.q;
        } else {
            i = this.n;
            i2 = this.p;
        }
        return i + i2;
    }

    public final void l(eu7 eu7Var) {
        if (this.r == Integer.MIN_VALUE) {
            p75.a("position() should be called first");
        }
        List list = this.g;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            fu7 fu7Var = (fu7) list.get(i);
            boolean z = this.c;
            if (z) {
                int i2 = fu7Var.E;
            } else {
                int i3 = fu7Var.D;
            }
            long j = this.t;
            this.j.a(i, this.b);
            if (this.e) {
                int i4 = (int) (j >> 32);
                if (!z) {
                    i4 = (this.r - i4) - (z ? fu7Var.E : fu7Var.D);
                }
                long j2 = j & 4294967295L;
                j = (((long) (z ? (this.r - ((int) j2)) - (z ? fu7Var.E : fu7Var.D) : (int) j2)) & 4294967295L) | (((long) i4) << 32);
            }
            long jC = ea5.c(j, this.h);
            if (z) {
                eu7.s(eu7Var, fu7Var, jC);
            } else {
                eu7.p(eu7Var, fu7Var, jC);
            }
        }
    }

    public final void m(int i, int i2, int i3, int i4, int i5, int i6) {
        long j;
        long j2;
        boolean z = this.c;
        this.r = z ? i4 : i3;
        if (!z) {
            i3 = i4;
        }
        if (z && this.f == ny5.E) {
            i2 = (i3 - i2) - this.d;
        }
        if (z) {
            j = ((long) i2) << 32;
            j2 = i;
        } else {
            j = ((long) i) << 32;
            j2 = i2;
        }
        this.t = j | (j2 & 4294967295L);
        this.u = i5;
        this.v = i6;
    }
}
