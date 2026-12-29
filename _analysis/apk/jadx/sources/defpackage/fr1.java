package defpackage;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fr1 implements AutoCloseable {
    public static final ie5 Q = new ie5(new ge0((byte) 17));
    public static final ie5 R = new ie5(new ge0((byte) 18));
    public String[] D;
    public StringReader E;
    public char[] F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public ArrayList M;
    public int N;
    public String O;
    public int P;

    public fr1(StringReader stringReader) throws oh0 {
        this.K = -1;
        this.N = 1;
        this.E = stringReader;
        this.F = (char[]) R.f1();
        this.D = (String[]) Q.f1();
        d();
    }

    public final int E() {
        return this.J + this.G;
    }

    public final void F() throws oh0 {
        int i = this.K;
        if (i == -1) {
            throw new oh0(new IOException("Mark invalid"), (byte) 19);
        }
        this.G = i;
        this.K = -1;
    }

    public final void I() {
        int i = this.G;
        if (i < 1) {
            throw new oh0(new IOException("WTF: No buffer left to unconsume."), (byte) 19);
        }
        this.G = i - 1;
    }

    public final void b() {
        this.G++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.AutoCloseable
    public final void close() {
        ie5 ie5Var = Q;
        ie5 ie5Var2 = R;
        try {
            StringReader stringReader = this.E;
            if (stringReader != null) {
                stringReader.close();
            }
        } catch (IOException unused) {
        } finally {
            this.E = null;
            char[] cArr = this.F;
            if (cArr != null) {
                Arrays.fill(cArr, 0, cArr.length, (char) 0);
            }
            Object obj = this.F;
            if (obj != null) {
                ie5Var2.v1(obj);
            }
            this.F = null;
            Object obj2 = this.D;
            if (obj2 != null) {
                ie5Var.v1(obj2);
            }
            this.D = null;
        }
    }

    public final void d() throws oh0 {
        int i;
        char[] cArr;
        if (this.L || (i = this.G) < this.I || this.K != -1) {
            return;
        }
        this.J += i;
        int i2 = this.H - i;
        this.H = i2;
        if (i2 > 0 && (cArr = this.F) != null) {
            oj0.W(cArr, cArr, 0, i, i2 + i);
        }
        this.G = 0;
        while (this.H < 2048) {
            try {
                StringReader stringReader = this.E;
                stringReader.getClass();
                char[] cArr2 = this.F;
                cArr2.getClass();
                int i3 = this.H;
                char[] cArr3 = this.F;
                cArr3.getClass();
                int i4 = stringReader.read(cArr2, i3, cArr3.length - this.H);
                if (i4 == -1) {
                    this.L = true;
                    break;
                } else if (i4 == 0) {
                    break;
                } else {
                    this.H += i4;
                }
            } catch (IOException e) {
                throw new oh0(e, (byte) 19);
            }
        }
        this.I = Math.min(this.H, 1024);
        ArrayList arrayList = this.M;
        if (arrayList != null) {
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int iQ = q(this.J);
                int i5 = iQ != -1 ? iQ : 0;
                ArrayList arrayList2 = this.M;
                arrayList2.getClass();
                Object obj = arrayList2.get(i5);
                obj.getClass();
                int iIntValue = ((Number) obj).intValue();
                this.N += i5;
                ArrayList arrayList3 = this.M;
                arrayList3.getClass();
                arrayList3.clear();
                ArrayList arrayList4 = this.M;
                arrayList4.getClass();
                arrayList4.add(Integer.valueOf(iIntValue));
            }
            int i6 = this.H;
            for (int i7 = this.G; i7 < i6; i7++) {
                char[] cArr4 = this.F;
                cArr4.getClass();
                if (cArr4[i7] == '\n') {
                    ArrayList arrayList5 = this.M;
                    arrayList5.getClass();
                    arrayList5.add(Integer.valueOf(this.J + 1 + i7));
                }
            }
        }
        this.O = null;
    }

    public final char e() {
        char c;
        d();
        int i = this.G;
        if (i >= this.H) {
            c = 65535;
        } else {
            char[] cArr = this.F;
            cArr.getClass();
            int i2 = this.G;
            c = cArr[i2];
            i = i2;
        }
        this.G = i + 1;
        return c;
    }

    public final String i(int i, vd4 vd4Var) {
        d();
        int i2 = this.G;
        int i3 = this.H;
        char[] cArr = this.F;
        int i4 = i2;
        while (i4 < i3 && (i == -1 || i4 - i2 < i)) {
            cArr.getClass();
            if (!((Boolean) vd4Var.invoke(Character.valueOf(cArr[i4]))).booleanValue()) {
                break;
            }
            i4++;
        }
        this.G = i4;
        return i4 > i2 ? rk3.h(this.F, this.D, i2, i4 - i2) : "";
    }

    public final String k(char c) throws oh0 {
        int i;
        d();
        int i2 = this.G;
        int i3 = this.H;
        while (true) {
            if (i2 >= i3) {
                i = -1;
                break;
            }
            char[] cArr = this.F;
            cArr.getClass();
            if (c == cArr[i2]) {
                i = i2 - this.G;
                break;
            }
            i2++;
        }
        if (i == -1) {
            return l();
        }
        String strH = rk3.h(this.F, this.D, this.G, i);
        this.G += i;
        return strH;
    }

    public final String l() throws oh0 {
        d();
        char[] cArr = this.F;
        String[] strArr = this.D;
        int i = this.G;
        String strH = rk3.h(cArr, strArr, i, this.H - i);
        this.G = this.H;
        return strH;
    }

    public final char m() {
        d();
        if (this.G >= this.H) {
            return (char) 65535;
        }
        char[] cArr = this.F;
        cArr.getClass();
        return cArr[this.G];
    }

    public final boolean n() throws oh0 {
        d();
        return this.G >= this.H;
    }

    public final int q(int i) {
        ArrayList arrayList = this.M;
        if (arrayList == null) {
            return 0;
        }
        arrayList.getClass();
        int iF = vec.f(arrayList, Integer.valueOf(i));
        return iF < -1 ? Math.abs(iF) - 2 : iF;
    }

    public final boolean r(String str) throws oh0 {
        str.getClass();
        d();
        d();
        int length = str.length();
        if (length <= this.H - this.G) {
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                char[] cArr = this.F;
                cArr.getClass();
                if (cCharAt == cArr[this.G + i]) {
                }
            }
            this.G = str.length() + this.G;
            return true;
        }
        return false;
    }

    public final boolean t(String str) {
        if (!y(str)) {
            return false;
        }
        this.G = str.length() + this.G;
        return true;
    }

    public final String toString() {
        if (this.H - this.G < 0) {
            return "";
        }
        char[] cArr = this.F;
        cArr.getClass();
        int i = this.G;
        return y5a.o0(cArr, i, (this.H - i) + i);
    }

    public final boolean v(char c) {
        if (n()) {
            return false;
        }
        char[] cArr = this.F;
        cArr.getClass();
        return cArr[this.G] == c;
    }

    public final boolean w(char... cArr) throws oh0 {
        if (!n()) {
            d();
            char[] cArr2 = this.F;
            cArr2.getClass();
            char c = cArr2[this.G];
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean x() {
        if (n()) {
            return false;
        }
        String[] strArr = f5a.a;
        char[] cArr = this.F;
        cArr.getClass();
        return f5a.d(cArr[this.G]);
    }

    public final boolean y(String str) throws oh0 {
        str.getClass();
        d();
        int length = str.length();
        if (length > this.H - this.G) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            char[] cArr = this.F;
            cArr.getClass();
            char c = cArr[this.G + i];
            if (cCharAt != c && Character.toUpperCase(cCharAt) != Character.toUpperCase(c)) {
                return false;
            }
        }
        return true;
    }

    public final int z(String str) throws oh0 {
        char[] cArr;
        d();
        char cCharAt = str.charAt(0);
        int i = this.G;
        while (i < this.H) {
            char[] cArr2 = this.F;
            cArr2.getClass();
            int i2 = 1;
            if (cCharAt != cArr2[i]) {
                do {
                    i++;
                    if (i >= this.H) {
                        break;
                    }
                    cArr = this.F;
                    cArr.getClass();
                } while (cCharAt != cArr[i]);
            }
            int i3 = i + 1;
            int length = (str.length() + i3) - 1;
            int i4 = this.H;
            if (i < i4 && length <= i4) {
                int i5 = i3;
                while (i5 < length) {
                    char cCharAt2 = str.charAt(i2);
                    char[] cArr3 = this.F;
                    cArr3.getClass();
                    if (cCharAt2 != cArr3[i5]) {
                        break;
                    }
                    i5++;
                    i2++;
                }
                if (i5 == length) {
                    return i - this.G;
                }
            }
            i = i3;
        }
        return -1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fr1(String str) {
        this(new StringReader(str));
        str.getClass();
    }
}
