package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hr1 {
    public static final lz8 a = sb7.b(qx4.k, new ra1(15), new n30(17));
    public static final long[] b;
    public static final byte[] c;

    static {
        long j;
        long j2;
        long j3;
        ha5 ha5Var = new ha5(0, 255, 1);
        ArrayList arrayList = new ArrayList(f02.a0(ha5Var, 10));
        Iterator it = ha5Var.iterator();
        while (true) {
            ga5 ga5Var = (ga5) it;
            if (!ga5Var.F) {
                break;
            }
            int iNextInt = ga5Var.nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                j = iNextInt;
                if (j < 97 || j > 102) {
                    if (j < 65 || j > 70) {
                        j2 = -1;
                    } else {
                        j3 = 55;
                    }
                    arrayList.add(Long.valueOf(j2));
                } else {
                    j3 = 87;
                }
            } else {
                j = iNextInt;
                j3 = 48;
            }
            j2 = j - j3;
            arrayList.add(Long.valueOf(j2));
        }
        b = e02.b1(arrayList);
        ha5 ha5Var2 = new ha5(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(f02.a0(ha5Var2, 10));
        Iterator it2 = ha5Var2.iterator();
        while (true) {
            ga5 ga5Var2 = (ga5) it2;
            if (!ga5Var2.F) {
                c = e02.V0(arrayList2);
                return;
            } else {
                int iNextInt2 = ga5Var2.nextInt();
                arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
            }
        }
    }

    public static final boolean a(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 - i != charSequence2.length()) {
            return false;
        }
        for (int i3 = i; i3 < i2; i3++) {
            int iCharAt = charSequence.charAt(i3);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            int iCharAt2 = charSequence2.charAt(i3 - i);
            if (65 <= iCharAt2 && iCharAt2 < 91) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    public static final int b(CharSequence charSequence, int i, int i2) {
        charSequence.getClass();
        int i3 = 0;
        while (i < i2) {
            int iCharAt = charSequence.charAt(i);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i3 = (i3 * 31) + iCharAt;
            i++;
        }
        return i3;
    }

    public static final void d(sp1 sp1Var, int i) {
        throw new NumberFormatException("Invalid number: " + ((Object) sp1Var) + ", wrong digit: " + sp1Var.charAt(i) + " at position " + i);
    }

    public static final long e(sp1 sp1Var) {
        int length = sp1Var.length();
        if (length > 19) {
            throw new NumberFormatException("Invalid number " + ((Object) sp1Var) + ": too large for Long type");
        }
        int i = 0;
        if (length != 19) {
            long j = 0;
            while (i < length) {
                long jCharAt = ((long) sp1Var.charAt(i)) - 48;
                if (jCharAt < 0 || jCharAt > 9) {
                    d(sp1Var, i);
                    throw null;
                }
                j = (j << 3) + (j << 1) + jCharAt;
                i++;
            }
            return j;
        }
        int length2 = sp1Var.length();
        long j2 = 0;
        while (i < length2) {
            long jCharAt2 = ((long) sp1Var.charAt(i)) - 48;
            if (jCharAt2 < 0 || jCharAt2 > 9) {
                d(sp1Var, i);
                throw null;
            }
            j2 = (j2 << 3) + (j2 << 1) + jCharAt2;
            if (j2 < 0) {
                throw new NumberFormatException("Invalid number " + ((Object) sp1Var) + ": too large for Long type");
            }
            i++;
        }
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(yd1 yd1Var, int i, oj2 oj2Var) {
        gr1 gr1Var;
        int i2;
        int i3;
        byte[] bArr;
        if (oj2Var instanceof gr1) {
            gr1Var = (gr1) oj2Var;
            int i4 = gr1Var.J;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                gr1Var.J = i4 - Integer.MIN_VALUE;
            } else {
                gr1Var = new gr1(oj2Var);
            }
        } else {
            gr1Var = new gr1(oj2Var);
        }
        Object obj = gr1Var.I;
        int i5 = gr1Var.J;
        il2 il2Var = il2.D;
        if (i5 != 0) {
            if (i5 != 1 && i5 != 2) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i6 = gr1Var.H;
            int i7 = gr1Var.G;
            int i8 = gr1Var.F;
            byte[] bArr2 = gr1Var.E;
            yd1 yd1Var2 = gr1Var.D;
            jy0.F(obj);
            i2 = i7;
            i = i8;
            bArr = bArr2;
            i3 = i6;
            yd1Var = yd1Var2;
            break;
        }
        jy0.F(obj);
        if (i <= 0) {
            fi3.j("Does only work for positive numbers");
            return null;
        }
        int i9 = 0;
        i2 = i;
        while (true) {
            i3 = i9 + 1;
            bArr = c;
            if (i9 < 8) {
                int i10 = i2 >>> 28;
                i2 <<= 4;
                if (i10 != 0) {
                    byte b2 = bArr[i10];
                    gr1Var.D = yd1Var;
                    gr1Var.E = bArr;
                    gr1Var.F = i;
                    gr1Var.G = i2;
                    gr1Var.H = i3;
                    gr1Var.J = 1;
                    if (s27.O(yd1Var, b2, gr1Var) != il2Var) {
                        break;
                    }
                } else {
                    i9 = i3;
                }
            }
            return il2Var;
        }
        while (true) {
            int i11 = i3 + 1;
            if (i3 >= 8) {
                return oab.a;
            }
            int i12 = i2 >>> 28;
            i2 <<= 4;
            byte b3 = bArr[i12];
            gr1Var.D = yd1Var;
            gr1Var.E = bArr;
            gr1Var.F = i;
            gr1Var.G = i2;
            gr1Var.H = i11;
            gr1Var.J = 2;
            if (s27.O(yd1Var, b3, gr1Var) == il2Var) {
                return il2Var;
            }
            i3 = i11;
        }
    }
}
