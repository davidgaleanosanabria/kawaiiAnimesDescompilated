package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class o81 implements f91, e91, Cloneable, ByteChannel {
    public pb9 D;
    public long E;

    @Override // defpackage.e91
    public final /* bridge */ /* synthetic */ e91 B(int i, byte[] bArr) {
        write(bArr, 0, i);
        return this;
    }

    @Override // defpackage.e91
    public final /* bridge */ /* synthetic */ e91 C(String str) {
        N(str);
        return this;
    }

    @Override // defpackage.f91
    public final String D(Charset charset) {
        charset.getClass();
        return q(this.E, charset);
    }

    public final void E(long j) {
        if (j == 0) {
            y(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        pb9 pb9VarV = v(i);
        byte[] bArr = pb9VarV.a;
        int i2 = pb9VarV.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        pb9VarV.c += i;
        this.E += (long) i;
    }

    public final void F(int i) {
        pb9 pb9VarV = v(4);
        byte[] bArr = pb9VarV.a;
        int i2 = pb9VarV.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        pb9VarV.c = i2 + 4;
        this.E += 4;
    }

    @Override // defpackage.f91
    public final byte[] G(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            nb9.g(dl4.i(j, "byteCount: "));
            return null;
        }
        if (this.E < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
        return bArr;
    }

    @Override // defpackage.gr9
    public final void H(long j, o81 o81Var) {
        pb9 pb9VarB;
        o81Var.getClass();
        if (o81Var == this) {
            fi3.j("source == this");
            return;
        }
        fpc.j(o81Var.E, 0L, j);
        while (j > 0) {
            pb9 pb9Var = o81Var.D;
            pb9Var.getClass();
            int i = pb9Var.c;
            pb9 pb9Var2 = o81Var.D;
            pb9Var2.getClass();
            long j2 = i - pb9Var2.b;
            int i2 = 0;
            if (j < j2) {
                pb9 pb9Var3 = this.D;
                pb9 pb9Var4 = pb9Var3 != null ? pb9Var3.g : null;
                if (pb9Var4 != null && pb9Var4.e) {
                    if ((((long) pb9Var4.c) + j) - ((long) (pb9Var4.d ? 0 : pb9Var4.b)) <= 8192) {
                        pb9 pb9Var5 = o81Var.D;
                        pb9Var5.getClass();
                        pb9Var5.d(pb9Var4, (int) j);
                        o81Var.E -= j;
                        this.E += j;
                        return;
                    }
                }
                pb9 pb9Var6 = o81Var.D;
                pb9Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > pb9Var6.c - pb9Var6.b) {
                    fi3.j("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    pb9VarB = pb9Var6.c();
                } else {
                    pb9VarB = xb9.b();
                    byte[] bArr = pb9Var6.a;
                    byte[] bArr2 = pb9VarB.a;
                    int i4 = pb9Var6.b;
                    oj0.T(0, i4, i4 + i3, bArr, bArr2);
                }
                pb9VarB.c = pb9VarB.b + i3;
                pb9Var6.b += i3;
                pb9 pb9Var7 = pb9Var6.g;
                pb9Var7.getClass();
                pb9Var7.b(pb9VarB);
                o81Var.D = pb9VarB;
            }
            pb9 pb9Var8 = o81Var.D;
            pb9Var8.getClass();
            long j3 = pb9Var8.c - pb9Var8.b;
            o81Var.D = pb9Var8.a();
            pb9 pb9Var9 = this.D;
            if (pb9Var9 == null) {
                this.D = pb9Var8;
                pb9Var8.g = pb9Var8;
                pb9Var8.f = pb9Var8;
            } else {
                pb9 pb9Var10 = pb9Var9.g;
                pb9Var10.getClass();
                pb9Var10.b(pb9Var8);
                pb9 pb9Var11 = pb9Var8.g;
                if (pb9Var11 == pb9Var8) {
                    fi3.n("cannot compact");
                    return;
                }
                pb9Var11.getClass();
                if (pb9Var11.e) {
                    int i5 = pb9Var8.c - pb9Var8.b;
                    pb9 pb9Var12 = pb9Var8.g;
                    pb9Var12.getClass();
                    int i6 = 8192 - pb9Var12.c;
                    pb9 pb9Var13 = pb9Var8.g;
                    pb9Var13.getClass();
                    if (!pb9Var13.d) {
                        pb9 pb9Var14 = pb9Var8.g;
                        pb9Var14.getClass();
                        i2 = pb9Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        pb9 pb9Var15 = pb9Var8.g;
                        pb9Var15.getClass();
                        pb9Var8.d(pb9Var15, i5);
                        pb9Var8.a();
                        xb9.a(pb9Var8);
                    }
                }
            }
            o81Var.E -= j3;
            this.E += j3;
            j -= j3;
        }
    }

    public final void I(int i) {
        pb9 pb9VarV = v(2);
        byte[] bArr = pb9VarV.a;
        int i2 = pb9VarV.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        pb9VarV.c = i2 + 2;
        this.E += 2;
    }

    public final void K(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            nb9.g(dl4.g(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            nb9.g(ll7.i(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            nb9.n(dl4.r(i2, "endIndex > string.length: ", " > "), str.length());
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                pb9 pb9VarV = v(1);
                byte[] bArr = pb9VarV.a;
                int i3 = pb9VarV.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = pb9VarV.c;
                int i6 = (i3 + i) - i5;
                pb9VarV.c = i5 + i6;
                this.E += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    pb9 pb9VarV2 = v(2);
                    byte[] bArr2 = pb9VarV2.a;
                    int i7 = pb9VarV2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    pb9VarV2.c = i7 + 2;
                    this.E += 2;
                } else if (55296 <= cCharAt2 && cCharAt2 < 56320) {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (56320 > cCharAt3 || cCharAt3 >= 57344) {
                        y(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        pb9 pb9VarV3 = v(4);
                        byte[] bArr3 = pb9VarV3.a;
                        int i10 = pb9VarV3.c;
                        bArr3[i10] = (byte) ((i9 >> 18) | 240);
                        bArr3[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                        bArr3[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                        bArr3[i10 + 3] = (byte) ((i9 & 63) | 128);
                        pb9VarV3.c = i10 + 4;
                        this.E += 4;
                        i += 2;
                    }
                } else if (56320 > cCharAt2 || cCharAt2 >= 57344) {
                    pb9 pb9VarV4 = v(3);
                    byte[] bArr4 = pb9VarV4.a;
                    int i11 = pb9VarV4.c;
                    bArr4[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr4[i11 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    bArr4[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    pb9VarV4.c = i11 + 3;
                    this.E += 3;
                } else {
                    y(63);
                }
                i++;
            }
        }
    }

    public final void N(String str) {
        str.getClass();
        K(0, str.length(), str);
    }

    @Override // defpackage.jx9
    public final long P(long j, o81 o81Var) {
        o81Var.getClass();
        if (j < 0) {
            nb9.g(dl4.i(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.E;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        o81Var.H(j, this);
        return j;
    }

    public final void Q(int i) {
        if (i < 128) {
            y(i);
            return;
        }
        if (i < 2048) {
            pb9 pb9VarV = v(2);
            byte[] bArr = pb9VarV.a;
            int i2 = pb9VarV.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            pb9VarV.c = i2 + 2;
            this.E += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            y(63);
            return;
        }
        if (i < 65536) {
            pb9 pb9VarV2 = v(3);
            byte[] bArr2 = pb9VarV2.a;
            int i3 = pb9VarV2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            pb9VarV2.c = i3 + 3;
            this.E += 3;
            return;
        }
        if (i > 1114111) {
            fi3.j("Unexpected code point: 0x".concat(fpc.S(i)));
            return;
        }
        pb9 pb9VarV3 = v(4);
        byte[] bArr3 = pb9VarV3.a;
        int i4 = pb9VarV3.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        pb9VarV3.c = i4 + 4;
        this.E += 4;
    }

    @Override // defpackage.f91
    public final InputStream W() {
        return new m81((Closeable) this, (byte) 0);
    }

    public final void b() throws EOFException {
        skip(this.E);
    }

    public final Object clone() {
        o81 o81Var = new o81();
        if (this.E == 0) {
            return o81Var;
        }
        pb9 pb9Var = this.D;
        pb9Var.getClass();
        pb9 pb9VarC = pb9Var.c();
        o81Var.D = pb9VarC;
        pb9VarC.g = pb9VarC;
        pb9VarC.f = pb9VarC;
        pb9 pb9Var2 = pb9Var;
        while (true) {
            pb9Var2 = pb9Var2.f;
            if (pb9Var2 == pb9Var) {
                o81Var.E = this.E;
                return o81Var;
            }
            pb9 pb9Var3 = pb9VarC.g;
            pb9Var3.getClass();
            pb9Var2.getClass();
            pb9Var3.b(pb9Var2.c());
        }
    }

    public final void d(o81 o81Var, long j, long j2) {
        o81Var.getClass();
        long j3 = j;
        fpc.j(this.E, j3, j2);
        if (j2 != 0) {
            o81Var.E += j2;
            pb9 pb9Var = this.D;
            while (true) {
                pb9Var.getClass();
                long j4 = pb9Var.c - pb9Var.b;
                if (j3 < j4) {
                    break;
                }
                j3 -= j4;
                pb9Var = pb9Var.f;
            }
            long j5 = j2;
            while (j5 > 0) {
                pb9Var.getClass();
                pb9 pb9VarC = pb9Var.c();
                int i = pb9VarC.b + ((int) j3);
                pb9VarC.b = i;
                pb9VarC.c = Math.min(i + ((int) j5), pb9VarC.c);
                pb9 pb9Var2 = o81Var.D;
                if (pb9Var2 == null) {
                    pb9VarC.g = pb9VarC;
                    pb9VarC.f = pb9VarC;
                    o81Var.D = pb9VarC;
                } else {
                    pb9 pb9Var3 = pb9Var2.g;
                    pb9Var3.getClass();
                    pb9Var3.b(pb9VarC);
                }
                j5 -= (long) (pb9VarC.c - pb9VarC.b);
                pb9Var = pb9Var.f;
                j3 = 0;
            }
        }
    }

    public final byte e(long j) {
        fpc.j(this.E, j, 1L);
        pb9 pb9Var = this.D;
        pb9Var.getClass();
        long j2 = this.E;
        if (j2 - j < j) {
            while (j2 > j) {
                pb9Var = pb9Var.g;
                pb9Var.getClass();
                j2 -= (long) (pb9Var.c - pb9Var.b);
            }
            return pb9Var.a[(int) ((((long) pb9Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = pb9Var.c;
            int i2 = pb9Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return pb9Var.a[(int) ((((long) i2) + j) - j3)];
            }
            pb9Var = pb9Var.f;
            pb9Var.getClass();
            j3 = j4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o81)) {
            return false;
        }
        long j = this.E;
        o81 o81Var = (o81) obj;
        if (j != o81Var.E) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        pb9 pb9Var = this.D;
        pb9Var.getClass();
        pb9 pb9Var2 = o81Var.D;
        pb9Var2.getClass();
        int i = pb9Var.b;
        int i2 = pb9Var2.b;
        long j2 = 0;
        while (j2 < this.E) {
            long jMin = Math.min(pb9Var.c - i, pb9Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (pb9Var.a[i] != pb9Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == pb9Var.c) {
                pb9Var = pb9Var.f;
                pb9Var.getClass();
                i = pb9Var.b;
            }
            if (i2 == pb9Var2.c) {
                pb9Var2 = pb9Var2.f;
                pb9Var2.getClass();
                i2 = pb9Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // defpackage.f91
    public final boolean g() {
        return this.E == 0;
    }

    @Override // defpackage.jx9
    public final tna h() {
        return tna.d;
    }

    public final int hashCode() {
        pb9 pb9Var = this.D;
        if (pb9Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = pb9Var.c;
            for (int i3 = pb9Var.b; i3 < i2; i3++) {
                i = (i * 31) + pb9Var.a[i3];
            }
            pb9Var = pb9Var.f;
            pb9Var.getClass();
        } while (pb9Var != this.D);
        return i;
    }

    public final long i(td1 td1Var) {
        int i;
        int i2;
        td1Var.getClass();
        byte[] bArr = td1Var.D;
        pb9 pb9Var = this.D;
        if (pb9Var == null) {
            return -1L;
        }
        long j = this.E;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                pb9Var = pb9Var.g;
                pb9Var.getClass();
                j -= (long) (pb9Var.c - pb9Var.b);
            }
            if (bArr.length == 2) {
                byte b = bArr[0];
                byte b2 = bArr[1];
                while (j < this.E) {
                    byte[] bArr2 = pb9Var.a;
                    i = (int) ((((long) pb9Var.b) + j2) - j);
                    int i3 = pb9Var.c;
                    while (true) {
                        if (i >= i3) {
                            j2 = ((long) (pb9Var.c - pb9Var.b)) + j;
                            pb9Var = pb9Var.f;
                            pb9Var.getClass();
                            j = j2;
                        } else {
                            byte b3 = bArr2[i];
                            if (b3 == b || b3 == b2) {
                                i2 = pb9Var.b;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return -1L;
            }
            while (j < this.E) {
                byte[] bArr3 = pb9Var.a;
                i = (int) ((((long) pb9Var.b) + j2) - j);
                int i4 = pb9Var.c;
                while (true) {
                    if (i < i4) {
                        byte b4 = bArr3[i];
                        int length = bArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i++;
                            } else if (b4 != bArr[i5]) {
                                i5++;
                            } else {
                                i2 = pb9Var.b;
                            }
                        }
                    } else {
                        j2 = ((long) (pb9Var.c - pb9Var.b)) + j;
                        pb9Var = pb9Var.f;
                        pb9Var.getClass();
                        j = j2;
                    }
                }
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = ((long) (pb9Var.c - pb9Var.b)) + j;
            if (j3 > 0) {
                break;
            }
            pb9Var = pb9Var.f;
            pb9Var.getClass();
            j = j3;
        }
        if (bArr.length == 2) {
            byte b5 = bArr[0];
            byte b6 = bArr[1];
            while (j < this.E) {
                byte[] bArr4 = pb9Var.a;
                i = (int) ((((long) pb9Var.b) + j2) - j);
                int i6 = pb9Var.c;
                while (true) {
                    if (i >= i6) {
                        j2 = ((long) (pb9Var.c - pb9Var.b)) + j;
                        pb9Var = pb9Var.f;
                        pb9Var.getClass();
                        j = j2;
                    } else {
                        byte b7 = bArr4[i];
                        if (b7 == b5 || b7 == b6) {
                            i2 = pb9Var.b;
                        } else {
                            i++;
                        }
                    }
                }
            }
            return -1L;
        }
        while (j < this.E) {
            byte[] bArr5 = pb9Var.a;
            i = (int) ((((long) pb9Var.b) + j2) - j);
            int i7 = pb9Var.c;
            while (true) {
                if (i < i7) {
                    byte b8 = bArr5[i];
                    int length2 = bArr.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            i++;
                        } else if (b8 == bArr[i8]) {
                            i2 = pb9Var.b;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    j2 = ((long) (pb9Var.c - pb9Var.b)) + j;
                    pb9Var = pb9Var.f;
                    pb9Var.getClass();
                    j = j2;
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + j;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.f91
    public final boolean j(long j) {
        return this.E >= j;
    }

    public final boolean k(long j, td1 td1Var) {
        long j2;
        long j3;
        pb9 pb9Var;
        long j4 = j;
        td1Var.getClass();
        byte[] bArr = td1Var.D;
        int length = bArr.length;
        if (length >= 0 && j4 >= 0) {
            long j5 = length;
            if (j4 + j5 <= this.E && length <= bArr.length) {
                if (length != 0) {
                    byte[] bArr2 = b.a;
                    long j6 = j4 + 1;
                    fpc.j(bArr.length, 0L, j5);
                    if (length <= 0) {
                        fi3.j("byteCount == 0");
                        return false;
                    }
                    if (j4 < 0) {
                        nb9.g(dl4.i(j4, "fromIndex < 0: "));
                        return false;
                    }
                    if (j4 > j6) {
                        StringBuilder sbR = ll7.r(j4, "fromIndex > toIndex: ", " > ");
                        sbR.append(j6);
                        throw new IllegalArgumentException(sbR.toString().toString());
                    }
                    long j7 = this.E;
                    if (j6 > j7) {
                        j6 = j7;
                    }
                    if (j4 == j6 || (pb9Var = this.D) == null) {
                        j2 = -1;
                        j3 = -1;
                    } else if (j7 - j4 >= j4) {
                        j3 = -1;
                        long j8 = 0;
                        while (true) {
                            long j9 = j8 + ((long) (pb9Var.c - pb9Var.b));
                            if (j9 > j4) {
                                break;
                            }
                            pb9Var = pb9Var.f;
                            pb9Var.getClass();
                            j8 = j9;
                        }
                        byte b = bArr[0];
                        long jMin = Math.min(j6, (this.E - j5) + 1);
                        loop4: while (true) {
                            if (j8 >= jMin) {
                                j2 = j3;
                                break;
                            }
                            byte[] bArr3 = pb9Var.a;
                            int iMin = (int) Math.min(pb9Var.c, (((long) pb9Var.b) + jMin) - j8);
                            for (int i = (int) ((((long) pb9Var.b) + j4) - j8); i < iMin; i++) {
                                if (bArr3[i] == b && b.a(pb9Var, i + 1, bArr, 1, length)) {
                                    j2 = ((long) (i - pb9Var.b)) + j8;
                                    break loop4;
                                }
                            }
                            j8 += (long) (pb9Var.c - pb9Var.b);
                            pb9Var = pb9Var.f;
                            pb9Var.getClass();
                            j4 = j8;
                        }
                    } else {
                        while (j7 > j4) {
                            pb9Var = pb9Var.g;
                            pb9Var.getClass();
                            j7 -= (long) (pb9Var.c - pb9Var.b);
                        }
                        j3 = -1;
                        byte b2 = bArr[0];
                        long jMin2 = Math.min(j6, (this.E - j5) + 1);
                        loop1: while (true) {
                            if (j7 >= jMin2) {
                                j2 = j3;
                                break;
                            }
                            byte[] bArr4 = pb9Var.a;
                            int iMin2 = (int) Math.min(pb9Var.c, (((long) pb9Var.b) + jMin2) - j7);
                            for (int i2 = (int) ((((long) pb9Var.b) + j4) - j7); i2 < iMin2; i2++) {
                                if (bArr4[i2] == b2 && b.a(pb9Var, i2 + 1, bArr, 1, length)) {
                                    j2 = ((long) (i2 - pb9Var.b)) + j7;
                                    break loop1;
                                }
                            }
                            j7 += (long) (pb9Var.c - pb9Var.b);
                            pb9Var = pb9Var.f;
                            pb9Var.getClass();
                            j4 = j7;
                        }
                    }
                    if (j2 == j3) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final td1 l(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            nb9.g(dl4.i(j, "byteCount: "));
            return null;
        }
        if (this.E < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new td1(G(j));
        }
        td1 td1VarT = t((int) j);
        skip(j);
        return td1VarT;
    }

    public final long m() throws EOFException {
        int i;
        if (this.E == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            pb9 pb9Var = this.D;
            pb9Var.getClass();
            byte[] bArr = pb9Var.a;
            int i3 = pb9Var.b;
            int i4 = pb9Var.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        z = true;
                        if (i2 != 0) {
                            break;
                        }
                        char[] cArr = ol.a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    o81 o81Var = new o81();
                    o81Var.E(j);
                    o81Var.y(b);
                    throw new NumberFormatException("Number too large: ".concat(o81Var.r()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.D = pb9Var.a();
                xb9.a(pb9Var);
            } else {
                pb9Var.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.D != null);
        this.E -= (long) i2;
        return j;
    }

    public final short n() throws EOFException {
        short s = readShort();
        return (short) (((65280 & s) >>> 8) | ((s & 255) << 8));
    }

    @Override // defpackage.f91
    public final byte[] p() {
        return G(this.E);
    }

    @Override // defpackage.f91
    public final km8 peek() {
        return new km8(new js7(this));
    }

    public final String q(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            nb9.g(dl4.i(j, "byteCount: "));
            return null;
        }
        if (this.E < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        pb9 pb9Var = this.D;
        pb9Var.getClass();
        int i = pb9Var.b;
        if (((long) i) + j > pb9Var.c) {
            return new String(G(j), charset);
        }
        int i2 = (int) j;
        String str = new String(pb9Var.a, i, i2, charset);
        int i3 = pb9Var.b + i2;
        pb9Var.b = i3;
        this.E -= j;
        if (i3 == pb9Var.c) {
            this.D = pb9Var.a();
            xb9.a(pb9Var);
        }
        return str;
    }

    public final String r() {
        return q(this.E, kr1.a);
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        fpc.j(bArr.length, i, i2);
        pb9 pb9Var = this.D;
        if (pb9Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, pb9Var.c - pb9Var.b);
        byte[] bArr2 = pb9Var.a;
        int i3 = pb9Var.b;
        oj0.T(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = pb9Var.b + iMin;
        pb9Var.b = i4;
        this.E -= (long) iMin;
        if (i4 == pb9Var.c) {
            this.D = pb9Var.a();
            xb9.a(pb9Var);
        }
        return iMin;
    }

    @Override // defpackage.f91
    public final byte readByte() throws EOFException {
        if (this.E == 0) {
            throw new EOFException();
        }
        pb9 pb9Var = this.D;
        pb9Var.getClass();
        int i = pb9Var.b;
        int i2 = pb9Var.c;
        int i3 = i + 1;
        byte b = pb9Var.a[i];
        this.E--;
        if (i3 != i2) {
            pb9Var.b = i3;
            return b;
        }
        this.D = pb9Var.a();
        xb9.a(pb9Var);
        return b;
    }

    @Override // defpackage.f91
    public final int readInt() throws EOFException {
        if (this.E < 4) {
            throw new EOFException();
        }
        pb9 pb9Var = this.D;
        pb9Var.getClass();
        int i = pb9Var.b;
        int i2 = pb9Var.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = pb9Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = i4 | (bArr[i3] & 255);
        this.E -= 4;
        if (i5 != i2) {
            pb9Var.b = i5;
            return i6;
        }
        this.D = pb9Var.a();
        xb9.a(pb9Var);
        return i6;
    }

    @Override // defpackage.f91
    public final short readShort() throws EOFException {
        if (this.E < 2) {
            throw new EOFException();
        }
        pb9 pb9Var = this.D;
        pb9Var.getClass();
        int i = pb9Var.b;
        int i2 = pb9Var.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = pb9Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = i4 | (bArr[i3] & 255);
        this.E -= 2;
        if (i5 == i2) {
            this.D = pb9Var.a();
            xb9.a(pb9Var);
        } else {
            pb9Var.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.f91
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            pb9 pb9Var = this.D;
            if (pb9Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, pb9Var.c - pb9Var.b);
            long j2 = iMin;
            this.E -= j2;
            j -= j2;
            int i = pb9Var.b + iMin;
            pb9Var.b = i;
            if (i == pb9Var.c) {
                this.D = pb9Var.a();
                xb9.a(pb9Var);
            }
        }
    }

    public final td1 t(int i) {
        if (i == 0) {
            return td1.G;
        }
        fpc.j(this.E, 0L, i);
        pb9 pb9Var = this.D;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            pb9Var.getClass();
            int i5 = pb9Var.c;
            int i6 = pb9Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            pb9Var = pb9Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 << 1];
        pb9 pb9Var2 = this.D;
        int i7 = 0;
        while (i2 < i) {
            pb9Var2.getClass();
            bArr[i7] = pb9Var2.a;
            i2 += pb9Var2.c - pb9Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = pb9Var2.b;
            pb9Var2.d = true;
            i7++;
            pb9Var2 = pb9Var2.f;
        }
        return new zb9(bArr, iArr);
    }

    public final String toString() {
        long j = this.E;
        if (j <= 2147483647L) {
            return t((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.E).toString());
    }

    @Override // defpackage.f91
    public final int u(nl7 nl7Var) throws EOFException {
        nl7Var.getClass();
        int iC = b.c(this, nl7Var, false);
        if (iC == -1) {
            return -1;
        }
        skip(nl7Var.D[iC].e());
        return iC;
    }

    public final pb9 v(int i) {
        if (i < 1 || i > 8192) {
            fi3.j("unexpected capacity");
            return null;
        }
        pb9 pb9Var = this.D;
        if (pb9Var == null) {
            pb9 pb9VarB = xb9.b();
            this.D = pb9VarB;
            pb9VarB.g = pb9VarB;
            pb9VarB.f = pb9VarB;
            return pb9VarB;
        }
        pb9 pb9Var2 = pb9Var.g;
        pb9Var2.getClass();
        if (pb9Var2.c + i <= 8192 && pb9Var2.e) {
            return pb9Var2;
        }
        pb9 pb9VarB2 = xb9.b();
        pb9Var2.b(pb9VarB2);
        return pb9VarB2;
    }

    public final void w(td1 td1Var) {
        td1Var.getClass();
        td1Var.u(this, td1Var.e());
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        fpc.j(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            pb9 pb9VarV = v(1);
            int iMin = Math.min(i3 - i, 8192 - pb9VarV.c);
            int i4 = i + iMin;
            oj0.T(pb9VarV.c, i, i4, bArr, pb9VarV.a);
            pb9VarV.c += iMin;
            i = i4;
        }
        this.E += j;
    }

    @Override // defpackage.e91
    public final /* bridge */ /* synthetic */ e91 writeByte(int i) {
        y(i);
        return this;
    }

    public final void x(jx9 jx9Var) {
        jx9Var.getClass();
        while (jx9Var.P(8192L, this) != -1) {
        }
    }

    public final void y(int i) {
        pb9 pb9VarV = v(1);
        byte[] bArr = pb9VarV.a;
        int i2 = pb9VarV.c;
        pb9VarV.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.E++;
    }

    public final void z(long j) {
        boolean z;
        if (j == 0) {
            y(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                N("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > b.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        pb9 pb9VarV = v(i);
        byte[] bArr = pb9VarV.a;
        int i2 = pb9VarV.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = b.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        pb9VarV.c += i;
        this.E += (long) i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.gr9
    public final void close() {
    }

    @Override // defpackage.f91
    public final o81 f() {
        return this;
    }

    @Override // defpackage.e91, defpackage.gr9, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            pb9 pb9VarV = v(1);
            int iMin = Math.min(i, 8192 - pb9VarV.c);
            byteBuffer.get(pb9VarV.a, pb9VarV.c, iMin);
            i -= iMin;
            pb9VarV.c += iMin;
        }
        this.E += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        pb9 pb9Var = this.D;
        if (pb9Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), pb9Var.c - pb9Var.b);
        byteBuffer.put(pb9Var.a, pb9Var.b, iMin);
        int i = pb9Var.b + iMin;
        pb9Var.b = i;
        this.E -= (long) iMin;
        if (i == pb9Var.c) {
            this.D = pb9Var.a();
            xb9.a(pb9Var);
        }
        return iMin;
    }
}
