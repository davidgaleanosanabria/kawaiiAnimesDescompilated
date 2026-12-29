package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p5c implements Iterable, Serializable {
    public static final o5c E = new o5c(n6c.a);
    public int D = 0;

    static {
        int i = l5c.a;
    }

    public static o5c s(byte[] bArr, int i, int i2) {
        try {
            return u(bArr, i, i2);
        } catch (s6c e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static o5c u(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return E;
        }
        x(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new o5c(bArr2);
    }

    public static int x(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            vwb.f(String.valueOf(i).length() + 44 + String.valueOf(i2).length(), "Beginning index larger than ending index: ", i, ", ", i2);
            return 0;
        }
        vwb.f(String.valueOf(i2).length() + 15 + String.valueOf(i3).length(), "End index: ", i2, " >= ", i3);
        return 0;
    }

    public static /* synthetic */ boolean y(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        x(i, i4, bArr.length);
        x(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract byte e(int i);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p5c)) {
            return false;
        }
        p5c p5cVar = (p5c) obj;
        int iF = f();
        if (iF != p5cVar.f()) {
            return false;
        }
        if (iF == 0) {
            return true;
        }
        int i = this.D;
        int i2 = p5cVar.D;
        if (i == 0 || i2 == 0 || i == i2) {
            return n(p5cVar);
        }
        return false;
    }

    public abstract int f();

    public abstract n5c h(int i, int i2);

    public final int hashCode() {
        int iQ = this.D;
        if (iQ == 0) {
            int iF = f();
            iQ = q(iF, iF);
            if (iQ == 0) {
                iQ = 1;
            }
            this.D = iQ;
        }
        return iQ;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new fd1(this);
    }

    public abstract void j(int i, byte[] bArr);

    public abstract void l(y5c y5cVar);

    public abstract boolean n(p5c p5cVar);

    public abstract int q(int i, int i2);

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iF = f();
        if (f() <= 50) {
            String[] strArr = l7c.a;
            strConcat = l7c.a(w());
        } else {
            n5c n5cVarH = h(0, 47);
            String[] strArr2 = l7c.a;
            strConcat = l7c.a(n5cVarH.w()).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iF);
        sb.append(" contents=\"");
        return rz1.o(sb, strConcat, "\">");
    }

    public final byte[] w() {
        int iF = f();
        if (iF == 0) {
            return n6c.a;
        }
        byte[] bArr = new byte[iF];
        j(iF, bArr);
        return bArr;
    }
}
