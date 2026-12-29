package defpackage;

import android.graphics.Typeface;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mv6 {
    public final jv6 a;
    public final char[] b;
    public final Typeface c;
    public final Object d = new Object();
    public final long[] e;
    public final b8b[] f;
    public final int g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final int[] k;

    public mv6(Typeface typeface, jv6 jv6Var) {
        int i;
        int i2;
        int i3;
        la laVar;
        this.c = typeface;
        this.a = jv6Var;
        int iA = jv6Var.a(6);
        int i4 = 0;
        if (iA != 0) {
            int i5 = iA + jv6Var.D;
            i = ((ByteBuffer) jv6Var.G).getInt(((ByteBuffer) jv6Var.G).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        this.e = new long[0];
        this.f = new b8b[0];
        this.g = 0;
        this.h = new int[0];
        this.i = new int[0];
        this.j = new int[0];
        this.k = new int[0];
        int iA2 = jv6Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + jv6Var.D;
            i2 = ((ByteBuffer) jv6Var.G).getInt(((ByteBuffer) jv6Var.G).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        this.f = new b8b[i2];
        this.g = i2;
        iv6 iv6Var = new iv6();
        for (int i7 = 0; i7 < i2; i7++) {
            jv6Var.d(iv6Var, i7);
            int iA3 = iv6Var.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) iv6Var.G).getInt(iA3 + iv6Var.D) : 0, this.b, i7 << 1);
        }
        if (i2 > 0) {
            jv6 jv6Var2 = this.a;
            b8b[] b8bVarArr = this.f;
            int i8 = this.g;
            a30 a30Var = new a30();
            a30Var.c = jv6Var2;
            a30Var.d = b8bVarArr;
            a30Var.a = i8;
            int[] iArr = new int[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                iArr[i9] = i9;
            }
            iv6 iv6Var2 = new iv6();
            sm2.G(iArr, (jv6) a30Var.c, (b8b[]) a30Var.d, new iv6(), new iv6(), 0, i8 - 1);
            int iJ = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < i8) {
                int iM = a30Var.m(iArr[i11], 0, iv6Var2);
                i10++;
                int i12 = i11;
                while (i12 < i8 && a30Var.m(iArr[i12], 0, iv6Var2) == iM) {
                    i12++;
                }
                int i13 = i12;
                iv6 iv6Var3 = iv6Var2;
                iJ += a30Var.j(iArr, i11, i13, 1, iv6Var3);
                i11 = i13;
                iv6Var2 = iv6Var3;
            }
            iv6 iv6Var4 = iv6Var2;
            a30Var.e = new long[iJ];
            a30Var.b = 0;
            if (i8 == 0) {
                laVar = new la(new long[0], new int[0], new int[0], new int[0], new int[0], (byte) 11);
            } else {
                int[] iArr2 = new int[i10];
                int[] iArr3 = new int[i10];
                vj4 vj4Var = new vj4();
                vj4Var.D = new int[1024];
                int i14 = 0;
                int i15 = 0;
                while (i14 < i8) {
                    int iM2 = a30Var.m(iArr[i14], 0, iv6Var4);
                    iArr2[i15] = iM2;
                    int i16 = i14;
                    while (i16 < i8 && a30Var.m(iArr[i16], 0, iv6Var4) == iM2) {
                        i16++;
                    }
                    int i17 = i16;
                    iArr3[i15] = a30Var.p(iArr, i14, i17, 1, 0, iv6Var4, vj4Var);
                    i15++;
                    i14 = i17;
                }
                int i18 = 0;
                int iMax = 0;
                while (true) {
                    i3 = 127744;
                    if (i18 >= i10) {
                        break;
                    }
                    int i19 = iArr2[i18];
                    if (i19 >= 127744 && i19 <= 131071) {
                        iMax = Math.max(iMax, i19);
                    }
                    i18++;
                }
                int i20 = iMax >= 127744 ? iMax - 127743 : 0;
                int[] iArr4 = new int[i20];
                Arrays.fill(iArr4, -1);
                int[] iArr5 = new int[448];
                Arrays.fill(iArr5, -1);
                int i21 = 0;
                for (int i22 = 0; i22 < i10; i22++) {
                    int i23 = iArr2[i22];
                    int i24 = i23 - 127744;
                    boolean z = i24 >= 0 && i24 < i20;
                    int i25 = i23 - 9728;
                    boolean z2 = i25 >= 0 && i25 < 448;
                    if (!z && !z2) {
                        i21++;
                    }
                }
                int[] iArr6 = new int[i21];
                int[] iArr7 = new int[i21];
                int i26 = 0;
                while (i4 < i10) {
                    int i27 = iArr2[i4];
                    int i28 = iArr3[i4];
                    int i29 = i3;
                    int i30 = i27 - i29;
                    if (i30 < 0 || i30 >= i20) {
                        int i31 = i27 - 9728;
                        if (i31 < 0 || i31 >= 448) {
                            iArr6[i26] = i27;
                            iArr7[i26] = i28;
                            i26++;
                        } else {
                            iArr5[i31] = i28;
                        }
                    } else {
                        iArr4[i30] = i28;
                    }
                    i4++;
                    i3 = i29;
                }
                laVar = new la((long[]) a30Var.e, iArr4, iArr5, iArr6, iArr7, (byte) 11);
            }
            this.e = (long[]) laVar.F;
            this.h = (int[]) laVar.G;
            this.i = (int[]) laVar.H;
            this.j = (int[]) laVar.E;
            this.k = (int[]) laVar.I;
        }
    }

    public static boolean b(int i) {
        if (i < 128) {
            return i < 64 && ((1 << i) & 287953333581250560L) != 0;
        }
        if (i >= 176 && i <= 8191) {
            return false;
        }
        if (i < 13056 || i > 65535) {
            return (i < 65536 || i > 126975) && i <= 131071;
        }
        return false;
    }

    public final b8b a(int i) {
        b8b b8bVar;
        b8b b8bVar2 = this.f[i];
        if (b8bVar2 != null) {
            return b8bVar2;
        }
        synchronized (this.d) {
            b8bVar = this.f[i];
            if (b8bVar == null) {
                b8bVar = new b8b(this, i);
                this.f[i] = b8bVar;
            }
        }
        return b8bVar;
    }
}
