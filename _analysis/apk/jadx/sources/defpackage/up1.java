package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class up1 implements CharSequence, Appendable {
    public final uf7 D;
    public ArrayList E;
    public char[] F;
    public String G;
    public boolean H;
    public int I;
    public int J;

    public up1() {
        uf7 uf7Var = zp1.a;
        uf7Var.getClass();
        this.D = uf7Var;
    }

    public final char[] a(int i) {
        ArrayList arrayList = this.E;
        if (arrayList != null) {
            char[] cArr = this.F;
            cArr.getClass();
            return (char[]) arrayList.get(i / cArr.length);
        }
        if (i >= 2048) {
            f(i);
            throw null;
        }
        char[] cArr2 = this.F;
        if (cArr2 != null) {
            return cArr2;
        }
        f(i);
        throw null;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            return this;
        }
        int i3 = i;
        while (i3 < i2) {
            char[] cArrD = d();
            int length = cArrD.length;
            int i4 = this.I;
            int i5 = length - i4;
            int iMin = Math.min(i2 - i3, i4);
            for (int i6 = 0; i6 < iMin; i6++) {
                cArrD[i5 + i6] = charSequence.charAt(i3 + i6);
            }
            i3 += iMin;
            this.I -= iMin;
        }
        this.G = null;
        this.J = (i2 - i) + this.J;
        return this;
    }

    public final CharSequence b(int i, int i2) {
        if (i == i2) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i2 - i);
        for (int i3 = i - (i % 2048); i3 < i2; i3 += 2048) {
            char[] cArrA = a(i3);
            int iMin = Math.min(i2 - i3, 2048);
            for (int iMax = Math.max(0, i - i3); iMax < iMin; iMax++) {
                sb.append(cArrA[iMax]);
            }
        }
        return sb;
    }

    public final char c(int i) {
        char[] cArrA = a(i);
        char[] cArr = this.F;
        cArr.getClass();
        return cArrA[i % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (i < 0) {
            nb9.g(dl4.g(i, "index is negative: "));
            return (char) 0;
        }
        if (i < this.J) {
            return c(i);
        }
        nb9.g(dl4.q(dl4.r(i, "index ", " is not in range [0, "), this.J, ')'));
        return (char) 0;
    }

    public final char[] d() {
        if (this.I != 0) {
            char[] cArr = this.F;
            cArr.getClass();
            return cArr;
        }
        char[] cArr2 = (char[]) this.D.o();
        char[] cArr3 = this.F;
        this.F = cArr2;
        this.I = cArr2.length;
        this.H = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.E;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.E = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    public final void e() {
        ArrayList arrayList = this.E;
        uf7 uf7Var = this.D;
        if (arrayList != null) {
            this.F = null;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                uf7Var.O(arrayList.get(i));
            }
        } else {
            char[] cArr = this.F;
            if (cArr != null) {
                uf7Var.O(cArr);
            }
            this.F = null;
        }
        this.H = true;
        this.E = null;
        this.G = null;
        this.J = 0;
        this.I = 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.J == charSequence.length()) {
                int i = this.J;
                for (int i2 = 0; i2 < i; i2++) {
                    if (c(i2) != charSequence.charAt(i2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i) {
        if (this.H) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" is not in range [0; ");
        char[] cArr = this.F;
        cArr.getClass();
        sb.append(cArr.length - this.I);
        sb.append(')');
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final int hashCode() {
        String str = this.G;
        if (str != null) {
            return str.hashCode();
        }
        int i = this.J;
        int iC = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iC = (iC * 31) + c(i2);
        }
        return iC;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.J;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("startIndex (" + i + ") should be less or equal to endIndex (" + i2 + ')').toString());
        }
        if (i < 0) {
            nb9.g(dl4.g(i, "startIndex is negative: "));
            return null;
        }
        if (i2 <= this.J) {
            return new sp1(this, i, i2);
        }
        nb9.g(dl4.q(dl4.r(i2, "endIndex (", ") is greater than length ("), this.J, ')'));
        return null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.G;
        if (str != null) {
            return str;
        }
        String string = b(0, this.J).toString();
        this.G = string;
        return string;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        char[] cArrD = d();
        char[] cArr = this.F;
        cArr.getClass();
        int length = cArr.length;
        int i = this.I;
        cArrD[length - i] = c;
        this.G = null;
        this.I = i - 1;
        this.J++;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}
