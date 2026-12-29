package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qd1 implements Iterable, Serializable {
    public static final nd1 E = new nd1(tb5.b);
    public static final eh6 F;
    public int D;

    static {
        Class cls = rh.a;
        F = new eh6((byte) 10);
    }

    public static int f(int i, int i2, int i3) {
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

    public static nd1 h(byte[] bArr, int i, int i2) {
        f(i, i + i2, bArr.length);
        F.getClass();
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new nd1(bArr2);
    }

    public static nd1 j(String str) {
        return new nd1(str.getBytes(tb5.a));
    }

    public abstract byte e(int i);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i = this.D;
        if (i != 0) {
            return i;
        }
        int size = size();
        nd1 nd1Var = (nd1) this;
        int iS = nd1Var.s();
        int i2 = size;
        for (int i3 = iS; i3 < iS + size; i3++) {
            i2 = (i2 * 31) + nd1Var.G[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.D = i2;
        return i2;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract void l(int i, byte[] bArr);

    public final byte[] n() {
        int size = size();
        if (size == 0) {
            return tb5.b;
        }
        byte[] bArr = new byte[size];
        l(size, bArr);
        return bArr;
    }

    public final String q(Charset charset) {
        if (size() == 0) {
            return "";
        }
        nd1 nd1Var = (nd1) this;
        return new String(nd1Var.G, nd1Var.s(), nd1Var.size(), charset);
    }

    public abstract int size();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = m61.m(this);
        } else {
            nd1 nd1Var = (nd1) this;
            int iF = f(0, 47, nd1Var.size());
            strConcat = m61.m(iF == 0 ? E : new hd1(nd1Var.G, nd1Var.s(), iF)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return rz1.o(sb, strConcat, "\">");
    }
}
