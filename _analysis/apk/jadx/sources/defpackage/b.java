package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(kr1.a);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final boolean a(pb9 pb9Var, int i, byte[] bArr, int i2, int i3) {
        pb9Var.getClass();
        int i4 = pb9Var.c;
        byte[] bArr2 = pb9Var.a;
        while (i2 < i3) {
            if (i == i4) {
                pb9Var = pb9Var.f;
                pb9Var.getClass();
                byte[] bArr3 = pb9Var.a;
                bArr2 = bArr3;
                i = pb9Var.b;
                i4 = pb9Var.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String b(long j, o81 o81Var) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (o81Var.e(j2) == 13) {
                String strQ = o81Var.q(j2, kr1.a);
                o81Var.skip(2L);
                return strQ;
            }
        }
        String strQ2 = o81Var.q(j, kr1.a);
        o81Var.skip(1L);
        return strQ2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009b A[LOOP:0: B:7:0x0018->B:46:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x009a A[SYNTHETIC] */
    public static final int c(o81 o81Var, nl7 nl7Var, boolean z) {
        int i;
        int i2;
        int i3;
        pb9 pb9Var;
        int i4;
        pb9 pb9Var2 = o81Var.D;
        if (pb9Var2 == null) {
            return !z ? -1 : -2;
        }
        byte[] bArr = pb9Var2.a;
        int i5 = pb9Var2.b;
        int i6 = pb9Var2.c;
        int[] iArr = nl7Var.E;
        pb9 pb9Var3 = pb9Var2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (pb9Var3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            pb9Var3 = pb9Var3.f;
                            pb9Var3.getClass();
                            int i16 = pb9Var3.b;
                            byte[] bArr2 = pb9Var3.a;
                            i2 = pb9Var3.c;
                            if (pb9Var3 == pb9Var2) {
                                i3 = i16;
                                bArr = bArr2;
                                pb9Var3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        pb9Var3.getClass();
                        pb9 pb9Var4 = pb9Var3.f;
                        pb9Var4.getClass();
                        i3 = pb9Var4.b;
                        byte[] bArr3 = pb9Var4.a;
                        i4 = pb9Var4.c;
                        if (pb9Var4 != pb9Var2) {
                            pb9Var = pb9Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            pb9Var = null;
                        }
                    } else {
                        pb9Var = pb9Var3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        pb9Var3 = pb9Var;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    pb9Var3 = pb9Var;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
