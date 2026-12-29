package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ld1 implements Iterable, Serializable {
    public static final od1 E = new od1(vb5.a);
    public static final kd1 F;
    public int D = 0;

    static {
        byte b = 10;
        F = sh.a() ? new wf7(b) : new qj4(b);
    }

    public static int e(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            fi3.m(dl4.h(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            fi3.m(ll7.i(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        fi3.m(ll7.i(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static od1 f(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return E;
        }
        e(i, i + i2, bArr.length);
        return new od1(F.b(bArr, i, i2));
    }

    public static boolean q(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        e(i, i4, bArr.length);
        e(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ld1)) {
            return false;
        }
        ld1 ld1Var = (ld1) obj;
        int size = size();
        if (size != ld1Var.size()) {
            return false;
        }
        if (size == 0) {
            return true;
        }
        int i = this.D;
        int i2 = ld1Var.D;
        if (i == 0 || i2 == 0 || i == i2) {
            return j(ld1Var);
        }
        return false;
    }

    public abstract void h(int i, byte[] bArr);

    public final int hashCode() {
        int iN = this.D;
        if (iN == 0) {
            int size = size();
            iN = n(size, size);
            if (iN == 0) {
                iN = 1;
            }
            this.D = iN;
        }
        return iN;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new fd1(this);
    }

    public abstract boolean j(ld1 ld1Var);

    public abstract byte l(int i);

    public abstract int n(int i, int i2);

    public abstract ld1 s(int i, int i2);

    public abstract int size();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        String strY = size() <= 50 ? q61.y(u()) : q61.y(s(0, 47).u()).concat("...");
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return rz1.o(sb, strY, "\">");
    }

    public final byte[] u() {
        int size = size();
        if (size == 0) {
            return vb5.a;
        }
        byte[] bArr = new byte[size];
        h(size, bArr);
        return bArr;
    }

    public abstract void w(a30 a30Var);
}
