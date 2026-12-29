package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nk3 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;
    public int e;
    public Object f;

    public nk3(n90 n90Var, long j) {
        this.a = (byte) 0;
        String str = n90Var.E;
        wz1 wz1Var = new wz1((byte) 1);
        wz1Var.d = str;
        wz1Var.b = -1;
        wz1Var.c = -1;
        this.f = wz1Var;
        this.b = ola.g(j);
        this.c = ola.f(j);
        this.d = -1;
        this.e = -1;
        int iG = ola.g(j);
        int iF = ola.f(j);
        if (iG < 0 || iG > str.length()) {
            fi3.m(ll7.i(iG, str.length(), "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iF < 0 || iF > str.length()) {
            fi3.m(ll7.i(iF, str.length(), "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iG <= iF) {
            return;
        }
        fi3.j(ll7.i(iG, iF, "Do not set reversed range: ", " > "));
        throw null;
    }

    public final void a() {
        int i;
        int i2 = this.d;
        i6c.z(i2 >= 0 && (i2 < (i = this.b) || (i2 == i && this.e == 0)));
    }

    public final boolean b(int i) {
        int i2 = this.d;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.e + i) - (i3 << 3);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 > this.b) {
                break;
            }
            if (q(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.b;
        return i4 < i6 || (i4 == i6 && i5 == 0);
    }

    public final boolean c() {
        int i = this.d;
        int i2 = this.e;
        int i3 = 0;
        while (this.d < this.b && !g()) {
            i3++;
        }
        boolean z = this.d == this.b;
        this.d = i;
        this.e = i2;
        return !z && b((i3 << 1) + 1);
    }

    public final void d(int i, int i2) {
        long jB = rk3.b(i, i2);
        ((wz1) this.f).z(i, i2, "");
        long jK = m61.K(rk3.b(this.b, this.c), jB);
        p(ola.g(jK));
        o(ola.f(jK));
        int i3 = this.d;
        if (i3 != -1) {
            long jK2 = m61.K(rk3.b(i3, this.e), jB);
            if (ola.d(jK2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = ola.g(jK2);
                this.e = ola.f(jK2);
            }
        }
    }

    public final char e(int i) {
        wz1 wz1Var = (wz1) this.f;
        tf4 tf4Var = (tf4) wz1Var.e;
        if (tf4Var == null) {
            return ((String) wz1Var.d).charAt(i);
        }
        if (i < wz1Var.b) {
            return ((String) wz1Var.d).charAt(i);
        }
        int iA = tf4Var.b - tf4Var.a();
        int i2 = wz1Var.b;
        if (i >= iA + i2) {
            return ((String) wz1Var.d).charAt(i - ((iA - wz1Var.c) + i2));
        }
        int i3 = i - i2;
        int i4 = tf4Var.d;
        char[] cArr = tf4Var.c;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + tf4Var.e];
    }

    public final ola f() {
        int i = this.d;
        if (i != -1) {
            return new ola(rk3.b(i, this.e));
        }
        return null;
    }

    public final boolean g() {
        boolean z = (((byte[]) this.f)[this.d] & (128 >> this.e)) != 0;
        r();
        return z;
    }

    public final int h(int i) {
        int i2;
        this.e += i;
        int i3 = 0;
        while (true) {
            i2 = this.e;
            int i4 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.e = i5;
            byte[] bArr = (byte[]) this.f;
            int i6 = this.d;
            i3 |= (bArr[i6] & 255) << i5;
            if (!q(i6 + 1)) {
                i4 = 1;
            }
            this.d = i6 + i4;
        }
        byte[] bArr2 = (byte[]) this.f;
        int i7 = this.d;
        int i8 = (i3 | ((bArr2[i7] & 255) >> (8 - i2))) & ((-1) >>> (32 - i));
        if (i2 == 8) {
            this.e = 0;
            this.d = i7 + (q(i7 + 1) ? 2 : 1);
        }
        a();
        return i8;
    }

    public final int i() {
        int i = 0;
        while (!g()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? h(i) : 0);
    }

    public final int j() {
        int i = i();
        return ((i + 1) / 2) * (i % 2 == 0 ? -1 : 1);
    }

    public final long k() {
        int i = this.d;
        if (i == 0) {
            l24.f();
            return 0L;
        }
        long[] jArr = (long[]) this.f;
        int i2 = this.b;
        long j = jArr[i2];
        this.b = (i2 + 1) & this.e;
        this.d = i - 1;
        return j;
    }

    public final void l(int i, int i2, String str) {
        wz1 wz1Var = (wz1) this.f;
        if (i < 0 || i > wz1Var.m()) {
            fi3.m(ll7.i(i, wz1Var.m(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > wz1Var.m()) {
            fi3.m(ll7.i(i2, wz1Var.m(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i > i2) {
            fi3.j(ll7.i(i, i2, "Do not set reversed range: ", " > "));
            return;
        }
        wz1Var.z(i, i2, str);
        p(str.length() + i);
        o(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public final void m(int i, int i2) {
        wz1 wz1Var = (wz1) this.f;
        if (i < 0 || i > wz1Var.m()) {
            fi3.m(ll7.i(i, wz1Var.m(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > wz1Var.m()) {
            fi3.m(ll7.i(i2, wz1Var.m(), "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            fi3.j(ll7.i(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public final void n(int i, int i2) {
        wz1 wz1Var = (wz1) this.f;
        if (i < 0 || i > wz1Var.m()) {
            fi3.m(ll7.i(i, wz1Var.m(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > wz1Var.m()) {
            fi3.m(ll7.i(i2, wz1Var.m(), "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            fi3.j(ll7.i(i, i2, "Do not set reversed range: ", " > "));
        } else {
            p(i);
            o(i2);
        }
    }

    public final void o(int i) {
        if (!(i >= 0)) {
            n75.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public final void p(int i) {
        if (!(i >= 0)) {
            n75.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    public final boolean q(int i) {
        int i2 = i - 2;
        if (this.c > i2 || i >= this.b) {
            return false;
        }
        byte[] bArr = (byte[]) this.f;
        return bArr[i] == 3 && bArr[i2] == 0 && bArr[i - 1] == 0;
    }

    public final void r() {
        int i = this.e + 1;
        this.e = i;
        if (i == 8) {
            this.e = 0;
            int i2 = this.d;
            this.d = i2 + (q(i2 + 1) ? 2 : 1);
        }
        a();
    }

    public final void s(int i) {
        int i2 = this.d;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.d = i4;
        int i5 = (i - (i3 << 3)) + this.e;
        this.e = i5;
        if (i5 > 7) {
            this.d = i4 + 1;
            this.e = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.d) {
                a();
                return;
            } else if (q(i2)) {
                this.d++;
                i2 += 2;
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return ((wz1) this.f).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ nk3(byte b) {
        this.a = b;
    }

    public nk3(byte[] bArr, int i, int i2) {
        this.a = (byte) 2;
        this.f = bArr;
        this.c = i;
        this.d = i;
        this.b = i2;
        this.e = 0;
        a();
    }
}
