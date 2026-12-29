package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class z46 implements v36 {
    public final int a;
    public final List b;
    public final boolean c;
    public final hf d;
    public final jf e;
    public final ny5 f;
    public final boolean g;
    public final int h;
    public final long i;
    public final Object j;
    public final Object k;
    public final uc0 l;
    public int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public boolean t;
    public int u = Integer.MIN_VALUE;
    public final int[] v;

    public z46(int i, List list, boolean z, hf hfVar, jf jfVar, ny5 ny5Var, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, uc0 uc0Var, long j2) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.d = hfVar;
        this.e = jfVar;
        this.f = ny5Var;
        this.g = z2;
        this.h = i4;
        this.i = j;
        this.j = obj;
        this.k = obj2;
        this.l = uc0Var;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            fu7 fu7Var = (fu7) list.get(i6);
            boolean z3 = this.c;
            i5 += z3 ? fu7Var.E : fu7Var.D;
            iMax = Math.max(iMax, !z3 ? fu7Var.E : fu7Var.D);
        }
        this.n = i5;
        this.s = iMax;
        this.v = new int[this.b.size() << 1];
        if (this.c) {
            this.r = this.h;
            this.p = i5;
            this.o = iMax;
            this.q = 0;
            return;
        }
        this.r = 0;
        this.p = iMax;
        this.o = i5;
        this.q = this.h;
    }

    @Override // defpackage.v36
    public final int a() {
        return this.q;
    }

    @Override // defpackage.v36
    public final int b() {
        return 1;
    }

    @Override // defpackage.v36
    public final int c() {
        return this.p;
    }

    @Override // defpackage.v36
    public final List d() {
        return this.b;
    }

    @Override // defpackage.v36
    public final int e() {
        return this.r;
    }

    @Override // defpackage.v36
    public final long f(int i) {
        if (i == 0 && this.b.size() == 0) {
            int i2 = this.m;
            return this.c ? ((long) i2) & 4294967295L : ((long) i2) << 32;
        }
        int i3 = i << 1;
        int[] iArr = this.v;
        return (((long) iArr[i3]) << 32) | (((long) iArr[i3 + 1]) & 4294967295L);
    }

    @Override // defpackage.v36
    public final int g() {
        return 0;
    }

    @Override // defpackage.v36
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.v36
    public final Object getKey() {
        return this.j;
    }

    @Override // defpackage.v36
    public final int h() {
        return this.o;
    }

    @Override // defpackage.v36
    public final void i() {
        this.t = true;
    }

    @Override // defpackage.v36
    public final void j(int i, int i2, int i3, int i4) {
        m(i, i3, i4);
    }

    public final int k() {
        int i;
        int i2;
        if (this.c) {
            i = this.p;
            i2 = this.r;
        } else {
            i = this.o;
            i2 = this.q;
        }
        int i3 = i + i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    public final void l(eu7 eu7Var) {
        if (this.u == Integer.MIN_VALUE) {
            p75.a("position() should be called first");
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            fu7 fu7Var = (fu7) list.get(i);
            boolean z = this.c;
            if (z) {
                int i2 = fu7Var.E;
            } else {
                int i3 = fu7Var.D;
            }
            long jF = f(i);
            this.l.a(i, this.j);
            if (this.g) {
                int i4 = this.u;
                int i5 = (int) (jF >> 32);
                jF = z ? (((long) i5) << 32) | (((long) ((i4 - ((int) (jF & 4294967295L))) - (z ? fu7Var.E : fu7Var.D))) & 4294967295L) : (((long) ((i4 - i5) - (z ? fu7Var.E : fu7Var.D))) << 32) | (((long) ((int) (jF & 4294967295L))) & 4294967295L);
            }
            long jC = ea5.c(jF, this.i);
            if (z) {
                eu7.s(eu7Var, fu7Var, jC);
            } else {
                eu7.p(eu7Var, fu7Var, jC);
            }
        }
    }

    public final void m(int i, int i2, int i3) {
        int i4;
        this.m = i;
        boolean z = this.c;
        this.u = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            fu7 fu7Var = (fu7) list.get(i5);
            int i6 = i5 << 1;
            int[] iArr = this.v;
            if (z) {
                hf hfVar = this.d;
                if (hfVar == null) {
                    throw dl4.e("null horizontalAlignment when isVertical == true");
                }
                iArr[i6] = hfVar.a(fu7Var.D, i2, this.f);
                iArr[i6 + 1] = i;
                i4 = fu7Var.E;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                jf jfVar = this.e;
                if (jfVar == null) {
                    throw dl4.e("null verticalAlignment when isVertical == false");
                }
                iArr[i7] = ((f31) jfVar).a(fu7Var.E, i3);
                i4 = fu7Var.D;
            }
            i += i4;
        }
    }
}
