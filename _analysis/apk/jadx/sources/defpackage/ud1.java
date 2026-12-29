package defpackage;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ud1 implements Iterable, Serializable {
    public static final md1 E = new md1(sb5.b);
    public static final jd1 F;
    public int D;

    static {
        F = qh.a() ? new py4((byte) 10) : new nj4((byte) 10);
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

    public static md1 h(byte[] bArr, int i, int i2) {
        f(i, i + i2, bArr.length);
        return new md1(F.b(bArr, i, i2));
    }

    public abstract byte e(int i);

    public final int hashCode() {
        int i = this.D;
        if (i != 0) {
            return i;
        }
        int size = size();
        md1 md1Var = (md1) this;
        int iN = md1Var.n();
        int i2 = size;
        for (int i3 = iN; i3 < iN + size; i3++) {
            i2 = (i2 * 31) + md1Var.G[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.D = i2;
        return i2;
    }

    public abstract void j(int i, byte[] bArr);

    public final byte[] l() {
        int size = size();
        if (size == 0) {
            return sb5.b;
        }
        byte[] bArr = new byte[size];
        j(size, bArr);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = jy0.j(this);
        } else {
            md1 md1Var = (md1) this;
            int iF = f(0, 47, md1Var.size());
            strConcat = jy0.j(iF == 0 ? E : new gd1(md1Var.G, md1Var.n(), iF)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return rz1.o(sb, strConcat, "\">");
    }
}
