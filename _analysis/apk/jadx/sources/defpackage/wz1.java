package defpackage;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wz1 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public wz1(CharSequence charSequence, int i, Locale locale) {
        this.a = (byte) 3;
        this.d = charSequence;
        if (charSequence.length() < 0) {
            n75.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            n75.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = 0;
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new qq1(charSequence, i));
    }

    public static /* synthetic */ String P(int i, int i2, byte b, String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + b + String.valueOf(i).length());
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i);
        return sb.toString();
    }

    public static int c(int i, int i2) {
        return e(i2) + j(i);
    }

    public static int d(int i, int i2) {
        return e(i2) + j(i);
    }

    public static int e(int i) {
        if (i >= 0) {
            return h(i);
        }
        return 10;
    }

    public static int f(int i, s2 s2Var) {
        return g(s2Var) + j(i);
    }

    public static int g(s2 s2Var) {
        int iC = s2Var.c();
        return h(iC) + iC;
    }

    public static int h(int i) {
        if ((i & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int i(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int j(int i) {
        return h(i << 3);
    }

    public static wz1 s(OutputStream outputStream, int i) {
        return new wz1(outputStream, new byte[i]);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    public final boolean A(int i) {
        ol3 ol3VarA;
        boolean z;
        boolean z2;
        CharSequence charSequence = (CharSequence) this.d;
        if (i > this.b && i < this.c) {
            if (ol3.d()) {
                ol3VarA = ol3.a();
                if (ol3VarA.c() != 1) {
                    ol3VarA = null;
                }
            } else {
                ol3VarA = null;
            }
            if (ol3VarA != null) {
                int i2 = i - 1;
                boolean z3 = ol3VarA.b(charSequence, i2) != -1;
                boolean z4 = ol3VarA.b(charSequence, i) != -1;
                if (z3) {
                    z = true;
                    if (!z4 || p(i)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z && z2) {
                        return true;
                    }
                } else if (z4) {
                    if (p(i2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (!z) {
                    }
                }
            }
        }
        return false;
    }

    public final synchronized int B() {
        return this.c;
    }

    public final void C(int i, int i2) throws IOException {
        O(i, 0);
        E(i2);
    }

    public final void D(int i, int i2) throws IOException {
        O(i, 0);
        E(i2);
    }

    public final void E(int i) throws IOException {
        if (i >= 0) {
            M(i);
        } else {
            N(i);
        }
    }

    public final void F(int i, s2 s2Var) throws IOException {
        O(i, 2);
        G(s2Var);
    }

    public final void G(s2 s2Var) throws IOException {
        M(s2Var.c());
        s2Var.f(this);
    }

    public final void H(int i) throws IOException {
        byte b = (byte) i;
        if (this.c == this.b) {
            y();
        }
        byte[] bArr = (byte[]) this.d;
        int i2 = this.c;
        this.c = i2 + 1;
        bArr[i2] = b;
    }

    public final void I(rd1 rd1Var) throws IOException {
        int size = rd1Var.size();
        int i = this.b;
        int i2 = this.c;
        int i3 = i - i2;
        byte[] bArr = (byte[]) this.d;
        if (i3 >= size) {
            rd1Var.h(0, i2, size, bArr);
            this.c += size;
            return;
        }
        rd1Var.h(0, i2, i3, bArr);
        int i4 = size - i3;
        this.c = i;
        y();
        if (i4 <= i) {
            rd1Var.h(i3, 0, i4, bArr);
            this.c = i4;
            return;
        }
        OutputStream outputStream = (OutputStream) this.e;
        if (i3 < 0) {
            fi3.f(30, i3, "Source offset < 0: ");
            return;
        }
        if (i4 < 0) {
            fi3.f(23, i4, "Length < 0: ");
            return;
        }
        int i5 = i3 + i4;
        if (i5 > rd1Var.size()) {
            fi3.f(39, i5, "Source end offset exceeded: ");
        } else if (i4 > 0) {
            rd1Var.B(outputStream, i3, i4);
        }
    }

    public final void J(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i = this.b;
        int i2 = this.c;
        int i3 = i - i2;
        byte[] bArr2 = (byte[]) this.d;
        if (i3 >= length) {
            System.arraycopy(bArr, 0, bArr2, i2, length);
            this.c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i2, i3);
        int i4 = length - i3;
        this.c = i;
        y();
        if (i4 > i) {
            ((OutputStream) this.e).write(bArr, i3, i4);
        } else {
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            this.c = i4;
        }
    }

    public final void K(int i) throws IOException {
        H(i & 255);
        H((i >> 8) & 255);
        H((i >> 16) & 255);
        H((i >> 24) & 255);
    }

    public final void L(long j) throws IOException {
        H(((int) j) & 255);
        H(((int) (j >> 8)) & 255);
        H(((int) (j >> 16)) & 255);
        H(((int) (j >> 24)) & 255);
        H(((int) (j >> 32)) & 255);
        H(((int) (j >> 40)) & 255);
        H(((int) (j >> 48)) & 255);
        H(((int) (j >> 56)) & 255);
    }

    public final void M(int i) throws IOException {
        while ((i & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
            H((i & 127) | 128);
            i >>>= 7;
        }
        H(i);
    }

    public final void N(long j) throws IOException {
        while (((-128) & j) != 0) {
            H((((int) j) & 127) | 128);
            j >>>= 7;
        }
        H((int) j);
    }

    public final void O(int i, int i2) throws IOException {
        M((i << 3) | i2);
    }

    public final void Q(int i, int i2) {
        Y((i << 3) | i2);
    }

    public final void R(int i, int i2) {
        Y(i << 3);
        X(i2);
    }

    public final void S(int i, int i2) {
        Y(i << 3);
        Y(i2);
    }

    public final void T(int i, int i2) {
        Y((i << 3) | 5);
        Z(i2);
    }

    public final void U(int i, long j) {
        Y(i << 3);
        a0(j);
    }

    public final void V(int i, long j) {
        Y((i << 3) | 1);
        b0(j);
    }

    public final void W(int i, String str) throws wy1 {
        int i2;
        char c;
        int i3;
        char c2;
        int i4;
        int i5;
        char cCharAt;
        Y((i << 3) | 2);
        int i6 = e3c.a;
        int i7 = this.c;
        try {
            int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i8 = i7 + iNumberOfLeadingZeros;
            this.c = i8;
            byte[] bArr = (byte[]) this.d;
            int length = bArr.length - i8;
            int length2 = str.length();
            int i9 = 0;
            while (true) {
                i2 = i8 + length;
                c = 128;
                if (i9 >= length2 || (i5 = i9 + i8) >= i2 || (cCharAt = str.charAt(i9)) >= 128) {
                    break;
                }
                bArr[i5] = (byte) cCharAt;
                i9++;
            }
            if (i9 != length2) {
                int i10 = i8 + i9;
                while (true) {
                    if (i9 >= length2) {
                        i3 = i10;
                    } else {
                        char cCharAt2 = str.charAt(i9);
                        if (cCharAt2 < c && i10 < i2) {
                            bArr[i10] = (byte) cCharAt2;
                            c2 = c;
                            i10++;
                        } else if (cCharAt2 < 2048 && i10 <= i2 - 2) {
                            bArr[i10] = (byte) ((cCharAt2 >>> 6) | 960);
                            bArr[i10 + 1] = (byte) ((cCharAt2 & '?') | c);
                            c2 = c;
                            i10 += 2;
                        } else if ((cCharAt2 < 55296 || cCharAt2 > 57343) && i10 <= i2 - 3) {
                            int i11 = i10 + 3;
                            bArr[i10] = (byte) ((cCharAt2 >>> '\f') | 480);
                            bArr[i10 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                            bArr[i10 + 2] = (byte) ((cCharAt2 & '?') | 128);
                            i10 = i11;
                            c2 = 128;
                        } else {
                            if (i10 <= i2 - 4) {
                                i9++;
                                if (i9 != str.length()) {
                                    char cCharAt3 = str.charAt(i9);
                                    if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                        int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                        int i12 = i10 + 3;
                                        bArr[i10] = (byte) ((codePoint >>> 18) | 240);
                                        c2 = 128;
                                        bArr[i10 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                        bArr[i10 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                        i10 += 4;
                                        bArr[i12] = (byte) ((codePoint & 63) | 128);
                                    }
                                }
                                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                                length2 = bytes.length;
                                if (length2 - i8 > length) {
                                    throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                                }
                                System.arraycopy(bytes, 0, bArr, i8, length2);
                            } else {
                                if (cCharAt2 < 55296 || cCharAt2 > 57343 || ((i4 = i9 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i4)))) {
                                    throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                                }
                                byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
                                length2 = bytes2.length;
                                if (length2 - i8 > length) {
                                    throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                                }
                                System.arraycopy(bytes2, 0, bArr, i8, length2);
                            }
                            i3 = length2 + i8;
                        }
                        i9++;
                        c = c2;
                        length2 = length2;
                    }
                }
            } else {
                i3 = length2 + i8;
            }
            int i13 = (i3 - i7) - iNumberOfLeadingZeros;
            int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(i13) * 9)) >>> 6;
            if (iNumberOfLeadingZeros2 != iNumberOfLeadingZeros) {
                System.arraycopy(bArr, i8, bArr, i7 + iNumberOfLeadingZeros2, i13);
            }
            this.c = i7;
            Y(i13);
            this.c = i7 + iNumberOfLeadingZeros2 + i13;
        } catch (IndexOutOfBoundsException e) {
            throw new wy1("CodedOutputStream was writing to a flat byte array and ran out of space.", e);
        }
    }

    public final void X(int i) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i >= 0) {
            Y(i);
            return;
        }
        int i2 = this.c;
        try {
            byte[] bArr = (byte[]) this.d;
            long j = i;
            int i3 = i2 + 1;
            try {
                bArr[i2] = (byte) (((int) j) | 128);
                int i4 = i2 + 2;
                try {
                    bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                    int i5 = i2 + 3;
                    bArr[i4] = (byte) (((int) (j >>> 14)) | 128);
                    i4 = i2 + 4;
                    bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                    int i6 = i2 + 5;
                    bArr[i4] = (byte) (((int) (j >>> 28)) | 128);
                    int i7 = i2 + 6;
                    try {
                        bArr[i6] = -1;
                        int i8 = i2 + 7;
                        bArr[i7] = -1;
                        i7 = i2 + 8;
                        bArr[i8] = -1;
                        i3 = i2 + 9;
                        bArr[i7] = -1;
                        i2 += 10;
                        bArr[i3] = 1;
                        this.c = i2;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i7;
                        throw new wy1(i2, this.b, 10, indexOutOfBoundsException, (byte) 11);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                i2 = i3;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0013: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:20), block:B:8:0x0012 */
    public final void Y(int i) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2;
        int i3 = this.c;
        int i4 = i & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
        try {
            byte[] bArr = (byte[]) this.d;
            try {
                if (i4 == 0) {
                    int i5 = i3 + 1;
                    bArr[i3] = (byte) i;
                    this.c = i5;
                    return;
                }
                int i6 = i3 + 1;
                bArr[i3] = (byte) (i | 128);
                int i7 = i >>> 7;
                if ((i7 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                    int i8 = i3 + 2;
                    bArr[i6] = (byte) i7;
                    this.c = i8;
                    return;
                }
                int i9 = i3 + 2;
                try {
                    bArr[i6] = (byte) (i7 | 128);
                    int i10 = i >>> 14;
                    if ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                        int i11 = i3 + 3;
                        bArr[i9] = (byte) i10;
                        this.c = i11;
                        return;
                    }
                    int i12 = i3 + 3;
                    bArr[i9] = (byte) (i10 | 128);
                    int i13 = i >>> 21;
                    if ((i13 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                        int i14 = i3 + 4;
                        bArr[i12] = (byte) i13;
                        this.c = i14;
                    } else {
                        i9 = i3 + 4;
                        bArr[i12] = (byte) (i13 | 128);
                        int i15 = i3 + 5;
                        bArr[i9] = (byte) (i >>> 28);
                        this.c = i15;
                    }
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i9;
                    throw new wy1(i3, this.b, 1, indexOutOfBoundsException, (byte) 11);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                i3 = i2;
            }
        } catch (IndexOutOfBoundsException e3) {
            indexOutOfBoundsException = e3;
        }
    }

    public final void Z(int i) {
        int i2 = this.c;
        try {
            byte[] bArr = (byte[]) this.d;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.c = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new wy1(i2, this.b, 4, e, (byte) 11);
        }
    }

    public final synchronized void a(Object obj, long j) {
        int i = this.c;
        if (i > 0) {
            if (j <= ((long[]) this.d)[((this.b + i) - 1) % ((Object[]) this.e).length]) {
                synchronized (this) {
                    try {
                        this.b = 0;
                        this.c = 0;
                        Arrays.fill((Object[]) this.e, (Object) null);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        k();
        int i2 = this.b;
        int i3 = this.c;
        Object[] objArr = (Object[]) this.e;
        int length = (i2 + i3) % objArr.length;
        ((long[]) this.d)[length] = j;
        objArr[length] = obj;
        this.c = i3 + 1;
    }

    public final void a0(long j) {
        long j2 = j & (-128);
        int i = this.c;
        try {
            byte[] bArr = (byte[]) this.d;
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.c = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            int i2 = i + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i3 = (int) j3;
            if (j4 == 0) {
                bArr[i2] = (byte) i3;
                this.c = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | 128);
            int i4 = i + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i5 = (int) j5;
            if (j6 == 0) {
                bArr[i4] = (byte) i5;
                this.c = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | 128);
            int i6 = i + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i7 = (int) j7;
            if (j8 == 0) {
                bArr[i6] = (byte) i7;
                this.c = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | 128);
            int i8 = i + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int i9 = (int) j9;
            if (j10 == 0) {
                bArr[i8] = (byte) i9;
                this.c = i + 5;
                return;
            }
            bArr[i8] = (byte) (i9 | 128);
            int i10 = i + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.c = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.c = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.c = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i + 8;
            long j17 = j >>> 56;
            int i17 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i16] = (byte) i17;
                this.c = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.c = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new wy1(i, this.b, 1, e, (byte) 11);
        }
    }

    public final void b(int i) {
        int i2 = this.b;
        int i3 = this.c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbS = dl4.s("Invalid offset: ", i, ". Valid range is [", i2, " , ");
        sbS.append(i3);
        sbS.append("]");
        n75.a(sbS.toString());
    }

    public final void b0(long j) {
        int i = this.c;
        try {
            byte[] bArr = (byte[]) this.d;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.c = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new wy1(i, this.b, 8, e, (byte) 11);
        }
    }

    public final void c0(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, (byte[]) this.d, this.c, i2);
            this.c += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new wy1(this.c, this.b, i2, e, (byte) 11);
        }
    }

    public final void k() {
        int length = ((Object[]) this.e).length;
        if (this.c < length) {
            return;
        }
        int i = length << 1;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.b;
        int i3 = length - i2;
        System.arraycopy((long[]) this.d, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.e, this.b, objArr, 0, i3);
        int i4 = this.b;
        if (i4 > 0) {
            System.arraycopy((long[]) this.d, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.e, 0, objArr, i3, this.b);
        }
        this.d = jArr;
        this.e = objArr;
        this.b = 0;
    }

    public final void l() throws IOException {
        y();
    }

    public final int m() {
        tf4 tf4Var = (tf4) this.e;
        String str = (String) this.d;
        if (tf4Var == null) {
            return str.length();
        }
        return (tf4Var.b - tf4Var.a()) + (str.length() - (this.c - this.b));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    public final boolean n(int i) {
        ol3 ol3VarA;
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b;
        int i3 = i2 + 1;
        int i4 = this.c;
        if (i > i4 || i3 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i5 = i - 1;
            if (i5 >= i4 || i2 > i5) {
                return false;
            }
            if (ol3.d()) {
                ol3VarA = ol3.a();
                if (ol3VarA.c() != 1) {
                    ol3VarA = null;
                }
            } else {
                ol3VarA = null;
            }
            if (ol3VarA == null || ol3VarA.b(charSequence, i5) == -1) {
                return false;
            }
        }
        return true;
    }

    public final boolean o(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return zab.r(Character.codePointBefore((CharSequence) this.d, i));
    }

    public final boolean p(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        CharSequence charSequence = (CharSequence) this.d;
        if (Character.isLowSurrogate(charSequence.charAt(i)) && i > i2) {
            int i3 = i - 1;
            if (Character.isHighSurrogate(charSequence.charAt(i3))) {
                i = i3;
            }
        }
        return Character.isLetterOrDigit(Character.codePointAt(charSequence, i));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    public final boolean q(int i) {
        ol3 ol3VarA;
        int i2 = this.b;
        int i3 = this.c;
        if (i >= i3 || i2 > i) {
            return false;
        }
        if (!p(i)) {
            if (i >= i3 || i2 > i) {
                return false;
            }
            if (ol3.d()) {
                ol3VarA = ol3.a();
                if (ol3VarA.c() != 1) {
                    ol3VarA = null;
                }
            } else {
                ol3VarA = null;
            }
            if (ol3VarA == null || ol3VarA.b((CharSequence) this.d, i) == -1) {
                return false;
            }
        }
        return true;
    }

    public final boolean r(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        return zab.r(Character.codePointAt((CharSequence) this.d, i));
    }

    public final int t(int i) {
        b(i);
        int iFollowing = ((BreakIterator) this.e).following(i);
        return (iFollowing == -1 || !A(iFollowing)) ? iFollowing : t(iFollowing);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                tf4 tf4Var = (tf4) this.e;
                String str = (String) this.d;
                if (tf4Var == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.b);
                sb.append(tf4Var.c, 0, tf4Var.d);
                char[] cArr = tf4Var.c;
                int i = tf4Var.e;
                sb.append(cArr, i, tf4Var.b - i);
                String str2 = (String) this.d;
                sb.append((CharSequence) str2, this.c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final synchronized Object u() {
        return this.c == 0 ? null : w();
    }

    public final synchronized Object v(long j) {
        Object objW;
        objW = null;
        while (this.c > 0 && j - ((long[]) this.d)[this.b] >= 0) {
            objW = w();
        }
        return objW;
    }

    public final Object w() {
        i6c.z(this.c > 0);
        Object[] objArr = (Object[]) this.e;
        int i = this.b;
        Object obj = objArr[i];
        objArr[i] = null;
        this.b = (i + 1) % objArr.length;
        this.c--;
        return obj;
    }

    public final int x(int i) {
        b(i);
        int iPreceding = ((BreakIterator) this.e).preceding(i);
        return (iPreceding == -1 || !A(iPreceding)) ? iPreceding : x(iPreceding);
    }

    public final void y() throws IOException {
        ((OutputStream) this.e).write((byte[]) this.d, 0, this.c);
        this.c = 0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00fc  */
    public final void z(int i, int i2, String str) {
        if (i > i2) {
            n75.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            n75.a("start must be non-negative, but was " + i);
        }
        tf4 tf4Var = (tf4) this.e;
        if (tf4Var == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            String str2 = (String) this.d;
            int i3 = i - iMin;
            str2.getClass();
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.d;
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            str3.getClass();
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            tf4 tf4Var2 = new tf4((byte) 0);
            tf4Var2.b = iMax;
            tf4Var2.c = cArr;
            tf4Var2.d = length;
            tf4Var2.e = i4;
            this.e = tf4Var2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > tf4Var.b - tf4Var.a()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            z(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > tf4Var.a()) {
            int iA = length2 - tf4Var.a();
            int i9 = tf4Var.b;
            do {
                i9 <<= 1;
            } while (i9 - tf4Var.b < iA);
            char[] cArr2 = new char[i9];
            oj0.W(tf4Var.c, cArr2, 0, 0, tf4Var.d);
            int i10 = tf4Var.b;
            int i11 = tf4Var.e;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            oj0.W(tf4Var.c, cArr2, i13, i11, i12 + i11);
            tf4Var.c = cArr2;
            tf4Var.b = i9;
            tf4Var.e = i13;
        }
        int i14 = tf4Var.d;
        if (i7 >= i14) {
            int iA2 = tf4Var.a() + i7;
            int iA3 = tf4Var.a() + i8;
            int i15 = tf4Var.e;
            char[] cArr3 = tf4Var.c;
            oj0.W(cArr3, cArr3, tf4Var.d, i15, iA2);
            i7 = tf4Var.d + (iA2 - i15);
            tf4Var.d = i7;
            tf4Var.e = iA3;
        } else if (i8 <= i14) {
            int i16 = i14 - i8;
            char[] cArr4 = tf4Var.c;
            oj0.W(cArr4, cArr4, tf4Var.e - i16, i8, i14);
            tf4Var.d = i7;
            tf4Var.e -= i16;
        } else if (i8 >= i14) {
            tf4Var.e = tf4Var.a() + i8;
            tf4Var.d = i7;
        } else {
            int iA4 = tf4Var.a() + i7;
            int iA5 = tf4Var.a() + i8;
            int i17 = tf4Var.e;
            char[] cArr5 = tf4Var.c;
            oj0.W(cArr5, cArr5, tf4Var.d, i17, iA4);
            i7 = tf4Var.d + (iA4 - i17);
            tf4Var.d = i7;
            tf4Var.e = iA5;
        }
        str.getChars(0, str.length(), tf4Var.c, i7);
        tf4Var.d = str.length() + tf4Var.d;
    }

    public wz1(int i, byte[] bArr) {
        this.a = (byte) 4;
        int length = bArr.length;
        if (((length - i) | i) >= 0) {
            this.d = bArr;
            this.c = 0;
            this.b = i;
        } else {
            Locale locale = Locale.US;
            fi3.j(ll7.i(length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
    }

    public wz1(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.d = new long[10];
                this.e = new Object[10];
                break;
        }
    }

    public wz1(OutputStream outputStream, byte[] bArr) {
        this.a = (byte) 0;
        this.e = outputStream;
        this.d = bArr;
        this.c = 0;
        this.b = bArr.length;
    }
}
