package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qz1 {
    public int a;
    public int b;
    public Object c;

    public qz1(bpa bpaVar) {
        this.c = bpaVar;
        this.b = -1;
    }

    public static qz1 M(InputStream inputStream) {
        if (inputStream != null) {
            return new r5c(inputStream);
        }
        q5c q5cVar = new q5c(n6c.a);
        try {
            q5cVar.m0(0);
            return q5cVar;
        } catch (s6c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract int A();

    public abstract long B();

    public void C() {
        this.a = -1;
        this.b = -1;
    }

    public abstract boolean D(int i);

    public final void E() throws kd5 {
        boolean zD;
        do {
            int iZ = z();
            if (iZ == 0) {
                return;
            }
            int i = this.a;
            int i2 = this.b;
            if (i + i2 >= 100) {
                throw new kd5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.b = i2 + 1;
            zD = D(iZ);
            this.b--;
        } while (zD);
    }

    public abstract void F(int i);

    public abstract int G();

    public abstract boolean H();

    public abstract int I();

    public abstract byte[] J(int i);

    public abstract int K(byte[] bArr, int i, int i2);

    public abstract void L(int i);

    public final void N() {
        if (this.a + this.b < 100) {
            return;
        }
        vwb.h("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void O() {
        boolean zR;
        do {
            int iP = P();
            if (iP == 0) {
                return;
            }
            N();
            this.b++;
            zR = R(iP);
            this.b--;
        } while (zR);
    }

    public abstract int P();

    public abstract void Q(int i);

    public abstract boolean R(int i);

    public abstract double S();

    public abstract float T();

    public abstract long U();

    public abstract long V();

    public abstract int W();

    public abstract long X();

    public abstract int Y();

    public abstract boolean Z();

    public abstract void a(int i);

    public abstract String a0();

    public abstract int b();

    public abstract String b0();

    public abstract boolean c();

    public abstract o5c c0();

    public final boolean d() {
        return ((bpa) this.c) == bpa.G;
    }

    public abstract byte[] d0();

    public final boolean e() {
        return ((bpa) this.c) == bpa.D;
    }

    public abstract int e0();

    public final boolean f() {
        return ((bpa) this.c) == bpa.J;
    }

    public abstract int f0();

    public final boolean g() {
        return ((bpa) this.c) == bpa.F;
    }

    public abstract int g0();

    public final boolean h() {
        return ((bpa) this.c) == bpa.E;
    }

    public abstract long h0();

    public abstract void i(int i);

    public abstract int i0();

    public abstract int j(int i);

    public abstract long j0();

    public abstract boolean k();

    public abstract int k0();

    public abstract od1 l();

    public abstract long l0();

    public abstract double m();

    public abstract int m0(int i);

    public abstract int n();

    public abstract int o();

    public abstract long p();

    public abstract float q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract String x();

    public abstract String y();

    public abstract int z();

    public qz1() {
    }
}
