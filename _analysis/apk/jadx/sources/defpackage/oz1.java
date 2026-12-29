package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oz1 {
    public int D;
    public Object E;

    public oz1(v2c v2cVar, int i) {
        if (v2cVar == null) {
            fi3.j("format options cannot be null");
            throw null;
        }
        if (i < 0) {
            fi3.j(rz1.n(new StringBuilder(String.valueOf(i).length() + 15), "invalid index: ", i));
            throw null;
        }
        this.D = i;
        this.E = v2cVar;
    }

    public static int b(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static int c(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long d(long j) {
        return (j >>> 1) ^ (-(j & 1));
    }

    public static long e(long j) {
        return (j >>> 1) ^ (-(j & 1));
    }

    public static int y(int i, FileInputStream fileInputStream) throws IOException {
        if ((i & 128) == 0) {
            return i;
        }
        int i2 = i & 127;
        int i3 = 7;
        while (i3 < 32) {
            int i4 = fileInputStream.read();
            if (i4 == -1) {
                throw id5.g();
            }
            i2 |= (i4 & 127) << i3;
            if ((i4 & 128) == 0) {
                return i2;
            }
            i3 += 7;
        }
        while (i3 < 64) {
            int i5 = fileInputStream.read();
            if (i5 == -1) {
                throw id5.g();
            }
            if ((i5 & 128) == 0) {
                return i2;
            }
            i3 += 7;
        }
        throw id5.d();
    }

    public abstract long A();

    public abstract int B();

    public abstract long C();

    public abstract String D();

    public abstract String E();

    public abstract int F();

    public abstract int G();

    public abstract long H();

    public abstract boolean I(int i);

    public final void J() throws id5 {
        boolean zI;
        do {
            int iF = F();
            if (iF == 0) {
                return;
            }
            int i = this.D;
            if (i >= 100) {
                throw new id5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.D = i + 1;
            zI = I(iF);
            this.D--;
        } while (zI);
    }

    public void K(s2c s2cVar, Object obj) {
        s2cVar.c(Integer.valueOf(obj.hashCode()), u2c.HEX, (v2c) this.E);
    }

    public abstract void a(int i);

    public abstract int f();

    public abstract boolean h();

    public abstract iub k(iub iubVar, List list);

    public abstract f8b l(ntb ntbVar, f8b f8bVar);

    public abstract void m(int i);

    public abstract int n(int i);

    public abstract boolean o();

    public abstract md1 p();

    public abstract nd1 q();

    public abstract double r();

    public abstract int s();

    public abstract int t();

    public abstract long u();

    public abstract float v();

    public abstract int w();

    public abstract long x();

    public abstract int z();

    public void i(ntb ntbVar) {
    }

    public void j(ntb ntbVar) {
    }

    public /* synthetic */ oz1() {
    }

    public oz1(int i) {
        this.D = i;
    }
}
