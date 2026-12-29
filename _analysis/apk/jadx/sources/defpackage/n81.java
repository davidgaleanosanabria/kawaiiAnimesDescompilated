package defpackage;

import java.io.EOFException;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class n81 implements kx9, AutoCloseable, Flushable {
    public ob9 D;
    public ob9 E;
    public long F;

    @Override // defpackage.kx9
    public final void T(long j) throws EOFException {
        if (j < 0) {
            nb9.g(dl4.i(j, "byteCount: "));
            return;
        }
        if (this.F >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.F + ", required: " + j + ')');
    }

    public final byte b(long j) {
        long j2 = 0;
        if (j < 0 || j >= this.F) {
            fi3.m(dl4.j(this.F, "))", ll7.r(j, "position (", ") is not within the range [0..size(")));
            return (byte) 0;
        }
        ob9 ob9Var = this.D;
        if (j == 0) {
            ob9Var.getClass();
            return ob9Var.c(0);
        }
        ob9Var.getClass();
        long j3 = this.F;
        if (j3 - j < j) {
            ob9 ob9Var2 = this.E;
            while (ob9Var2 != null && j3 > j) {
                j3 -= (long) (ob9Var2.c - ob9Var2.b);
                if (j3 <= j) {
                    break;
                }
                ob9Var2 = ob9Var2.g;
            }
            ob9Var2.getClass();
            return ob9Var2.c((int) (j - j3));
        }
        ob9 ob9Var3 = this.D;
        while (ob9Var3 != null) {
            long j4 = ((long) (ob9Var3.c - ob9Var3.b)) + j2;
            if (j4 > j) {
                break;
            }
            ob9Var3 = ob9Var3.f;
            j2 = j4;
        }
        ob9Var3.getClass();
        return ob9Var3.c((int) (j - j2));
    }

    public final nn8 e() {
        return new nn8(new ks7(this));
    }

    @Override // defpackage.kx9
    public final boolean g() {
        return this.F == 0;
    }

    public final int i(byte[] bArr, int i, int i2) {
        od7.d(bArr.length, i, i2);
        ob9 ob9Var = this.D;
        if (ob9Var == null) {
            return -1;
        }
        int iMin = Math.min(i2 - i, ob9Var.b());
        int i3 = (i + iMin) - i;
        byte[] bArr2 = ob9Var.a;
        int i4 = ob9Var.b;
        oj0.T(i, i4, i4 + i3, bArr2, bArr);
        ob9Var.b += i3;
        this.F -= (long) iMin;
        if (gyb.p(ob9Var)) {
            l();
        }
        return iMin;
    }

    @Override // defpackage.kx9
    public final boolean j(long j) {
        if (j >= 0) {
            return this.F >= j;
        }
        nb9.g(ll7.j(j, "byteCount: ", " < 0"));
        return false;
    }

    public final void k(n81 n81Var, long j) throws EOFException {
        n81Var.getClass();
        if (j < 0) {
            nb9.g(ll7.j(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = this.F;
        if (j2 >= j) {
            n81Var.t(this, j);
        } else {
            n81Var.t(this, j2);
            throw new EOFException(dl4.j(this.F, " bytes were written.", ll7.r(j, "Buffer exhausted before writing ", " bytes. Only ")));
        }
    }

    public final void l() {
        ob9 ob9Var = this.D;
        ob9Var.getClass();
        ob9 ob9Var2 = ob9Var.f;
        this.D = ob9Var2;
        if (ob9Var2 == null) {
            this.E = null;
        } else {
            ob9Var2.g = null;
        }
        ob9Var.f = null;
        yb9.a(ob9Var);
    }

    public final /* synthetic */ void m() {
        ob9 ob9Var = this.E;
        ob9Var.getClass();
        ob9 ob9Var2 = ob9Var.g;
        this.E = ob9Var2;
        if (ob9Var2 == null) {
            this.D = null;
        } else {
            ob9Var2.f = null;
        }
        ob9Var.g = null;
        yb9.a(ob9Var);
    }

    public final long n(ml8 ml8Var) {
        ml8Var.getClass();
        long j = 0;
        while (true) {
            long jS = ml8Var.s(this, 8192L);
            if (jS == -1) {
                return j;
            }
            j += jS;
        }
    }

    public final long q(n81 n81Var) {
        n81Var.getClass();
        long j = this.F;
        if (j > 0) {
            n81Var.t(this, j);
        }
        return j;
    }

    public final /* synthetic */ ob9 r(int i) {
        if (i < 1 || i > 8192) {
            nb9.g(dl4.h(i, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        ob9 ob9Var = this.E;
        if (ob9Var == null) {
            ob9 ob9VarB = yb9.b();
            this.D = ob9VarB;
            this.E = ob9VarB;
            return ob9VarB;
        }
        if (ob9Var.c + i <= 8192 && ob9Var.e) {
            return ob9Var;
        }
        ob9 ob9VarB2 = yb9.b();
        ob9Var.e(ob9VarB2);
        this.E = ob9VarB2;
        return ob9VarB2;
    }

    @Override // defpackage.kx9
    public final byte readByte() throws EOFException {
        ob9 ob9Var = this.D;
        if (ob9Var == null) {
            throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.F + ", required: 1)");
        }
        int iB = ob9Var.b();
        if (iB == 0) {
            l();
            return readByte();
        }
        byte[] bArr = ob9Var.a;
        int i = ob9Var.b;
        ob9Var.b = i + 1;
        byte b = bArr[i];
        this.F--;
        if (iB == 1) {
            l();
        }
        return b;
    }

    @Override // defpackage.ml8
    public final long s(n81 n81Var, long j) {
        if (j < 0) {
            nb9.g(ll7.j(j, "byteCount (", ") < 0"));
            return 0L;
        }
        long j2 = this.F;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        n81Var.t(this, j);
        return j;
    }

    public final void skip(long j) throws EOFException {
        if (j < 0) {
            nb9.g(ll7.j(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            ob9 ob9Var = this.D;
            if (ob9Var == null) {
                throw new EOFException(ll7.j(j, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j2, ob9Var.c - ob9Var.b);
            long j3 = iMin;
            this.F -= j3;
            j2 -= j3;
            int i = ob9Var.b + iMin;
            ob9Var.b = i;
            if (i == ob9Var.c) {
                l();
            }
        }
    }

    public final void t(n81 n81Var, long j) {
        ob9 ob9VarB;
        if (n81Var == this) {
            fi3.j("source == this");
            return;
        }
        od7.e(n81Var.F, j);
        while (j > 0) {
            ob9 ob9Var = n81Var.D;
            ob9Var.getClass();
            int i = 0;
            if (j < ob9Var.b()) {
                ob9 ob9Var2 = this.E;
                if (ob9Var2 != null && ob9Var2.e) {
                    long j2 = ((long) ob9Var2.c) + j;
                    zo8 zo8Var = ob9Var2.d;
                    if (j2 - ((long) ((zo8Var == null || zo8Var.a <= 0) ? ob9Var2.b : 0)) <= 8192) {
                        ob9 ob9Var3 = n81Var.D;
                        ob9Var3.getClass();
                        ob9Var3.g(ob9Var2, (int) j);
                        n81Var.F -= j;
                        this.F += j;
                        return;
                    }
                }
                ob9 ob9Var4 = n81Var.D;
                ob9Var4.getClass();
                int i2 = (int) j;
                if (i2 <= 0 || i2 > ob9Var4.c - ob9Var4.b) {
                    fi3.j("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    ob9VarB = ob9Var4.f();
                } else {
                    ob9VarB = yb9.b();
                    byte[] bArr = ob9Var4.a;
                    byte[] bArr2 = ob9VarB.a;
                    int i3 = ob9Var4.b;
                    oj0.T(0, i3, i3 + i2, bArr, bArr2);
                }
                ob9VarB.c = ob9VarB.b + i2;
                ob9Var4.b += i2;
                ob9 ob9Var5 = ob9Var4.g;
                if (ob9Var5 != null) {
                    ob9Var5.e(ob9VarB);
                } else {
                    ob9VarB.f = ob9Var4;
                    ob9Var4.g = ob9VarB;
                }
                n81Var.D = ob9VarB;
            }
            ob9 ob9Var6 = n81Var.D;
            ob9Var6.getClass();
            long jB = ob9Var6.b();
            ob9 ob9VarD = ob9Var6.d();
            n81Var.D = ob9VarD;
            if (ob9VarD == null) {
                n81Var.E = null;
            }
            if (this.D == null) {
                this.D = ob9Var6;
                this.E = ob9Var6;
            } else {
                ob9 ob9Var7 = this.E;
                ob9Var7.getClass();
                ob9Var7.e(ob9Var6);
                ob9 ob9Var8 = ob9Var6.g;
                if (ob9Var8 == null) {
                    fi3.n("cannot compact");
                    return;
                }
                if (ob9Var8.e) {
                    int i4 = ob9Var6.c - ob9Var6.b;
                    int i5 = 8192 - ob9Var8.c;
                    ob9Var8.getClass();
                    zo8 zo8Var2 = ob9Var8.d;
                    if (zo8Var2 == null || zo8Var2.a <= 0) {
                        ob9 ob9Var9 = ob9Var6.g;
                        ob9Var9.getClass();
                        i = ob9Var9.b;
                    }
                    if (i4 <= i5 + i) {
                        ob9 ob9Var10 = ob9Var6.g;
                        ob9Var10.getClass();
                        ob9Var6.g(ob9Var10, i4);
                        if (ob9Var6.d() != null) {
                            fi3.n("Check failed.");
                            return;
                        } else {
                            yb9.a(ob9Var6);
                            ob9Var6 = ob9Var10;
                        }
                    }
                }
                this.E = ob9Var6;
                if (ob9Var6.g == null) {
                    this.D = ob9Var6;
                }
            }
            n81Var.F -= jB;
            this.F += jB;
            j -= jB;
        }
    }

    public final String toString() {
        long j = this.F;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin << 1) + (this.F > 64 ? 1 : 0));
        int i = 0;
        for (ob9 ob9Var = this.D; ob9Var != null; ob9Var = ob9Var.f) {
            int i2 = 0;
            while (i < iMin && i2 < ob9Var.b()) {
                int i3 = i2 + 1;
                byte bC = ob9Var.c(i2);
                i++;
                char[] cArr = od7.n;
                sb.append(cArr[(bC >> 4) & 15]);
                sb.append(cArr[bC & 15]);
                i2 = i3;
            }
        }
        if (this.F > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.F + " hex=" + ((Object) sb) + ')';
    }

    public final void v(kx9 kx9Var, long j) {
        kx9Var.getClass();
        if (j < 0) {
            nb9.g(ll7.j(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            long jS = kx9Var.s(this, j2);
            if (jS == -1) {
                throw new EOFException(dl4.j(j - j2, " were read.", ll7.r(j, "Source exhausted before reading ", " bytes. Only ")));
            }
            j2 -= jS;
        }
    }

    public final void w(byte b) {
        ob9 ob9VarR = r(1);
        byte[] bArr = ob9VarR.a;
        int i = ob9VarR.c;
        ob9VarR.c = i + 1;
        bArr[i] = b;
        this.F++;
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        od7.d(bArr.length, i, i2);
        int i3 = i;
        while (i3 < i2) {
            ob9 ob9VarR = r(1);
            int iMin = Math.min(i2 - i3, ob9VarR.a()) + i3;
            oj0.T(ob9VarR.c, i3, iMin, bArr, ob9VarR.a);
            ob9VarR.c = (iMin - i3) + ob9VarR.c;
            i3 = iMin;
        }
        this.F += (long) (i2 - i);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    public final void d() {
    }

    @Override // defpackage.kx9
    public final n81 f() {
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() {
    }
}
