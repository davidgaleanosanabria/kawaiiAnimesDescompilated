package defpackage;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rd1 implements Iterable {
    public static final bc6 D = new bc6(new byte[0]);

    public static rd1 e(Iterator it, int i) {
        if (i == 1) {
            return (rd1) it.next();
        }
        int i2 = i >>> 1;
        return e(it, i2).f(e(it, i - i2));
    }

    public static pd1 s() {
        return new pd1();
    }

    public final String A() {
        try {
            return z();
        } catch (UnsupportedEncodingException e) {
            l24.o("UTF-8 not supported?", e);
            return null;
        }
    }

    public abstract void B(OutputStream outputStream, int i, int i2);

    public final rd1 f(rd1 rd1Var) {
        int size = size();
        int size2 = rd1Var.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb = new StringBuilder(53);
            sb.append("ByteString would be too long: ");
            sb.append(size);
            sb.append("+");
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        int[] iArr = pz8.K;
        pz8 pz8Var = this instanceof pz8 ? (pz8) this : null;
        if (rd1Var.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return rd1Var;
        }
        int size3 = rd1Var.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = rd1Var.size();
            byte[] bArr = new byte[size4 + size5];
            h(0, 0, size4, bArr);
            rd1Var.h(0, size4, size5, bArr);
            return new bc6(bArr);
        }
        if (pz8Var != null) {
            rd1 rd1Var2 = pz8Var.F;
            rd1 rd1Var3 = pz8Var.G;
            if (rd1Var.size() + rd1Var3.size() < 128) {
                int size6 = rd1Var3.size();
                int size7 = rd1Var.size();
                byte[] bArr2 = new byte[size6 + size7];
                rd1Var3.h(0, 0, size6, bArr2);
                rd1Var.h(0, size6, size7, bArr2);
                return new pz8(rd1Var2, new bc6(bArr2));
            }
            if (rd1Var2.l() > rd1Var3.l() && pz8Var.I > rd1Var.l()) {
                return new pz8(rd1Var2, new pz8(rd1Var3, rd1Var));
            }
        }
        if (size3 >= pz8.K[Math.max(l(), rd1Var.l()) + 1]) {
            return new pz8(this, rd1Var);
        }
        cdc cdcVar = new cdc((byte) 29);
        cdcVar.m(this);
        cdcVar.m(rd1Var);
        Stack stack = (Stack) cdcVar.E;
        rd1 pz8Var2 = (rd1) stack.pop();
        while (!stack.isEmpty()) {
            pz8Var2 = new pz8((rd1) stack.pop(), pz8Var2);
        }
        return pz8Var2;
    }

    public final void h(int i, int i2, int i3, byte[] bArr) {
        if (i < 0) {
            fi3.f(30, i, "Source offset < 0: ");
            return;
        }
        if (i2 < 0) {
            fi3.f(30, i2, "Target offset < 0: ");
            return;
        }
        if (i3 < 0) {
            fi3.f(23, i3, "Length < 0: ");
            return;
        }
        int i4 = i + i3;
        if (i4 > size()) {
            fi3.f(34, i4, "Source end offset < 0: ");
            return;
        }
        int i5 = i2 + i3;
        if (i5 > bArr.length) {
            fi3.f(34, i5, "Target end offset < 0: ");
        } else if (i3 > 0) {
            j(i, i2, i3, bArr);
        }
    }

    public abstract void j(int i, int i2, int i3, byte[] bArr);

    public int l() {
        return 0;
    }

    public boolean n() {
        return true;
    }

    public abstract boolean q();

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract int u(int i, int i2, int i3);

    public abstract int w(int i, int i2, int i3);

    public abstract int x();

    public final byte[] y() {
        int size = size();
        if (size == 0) {
            return ub5.a;
        }
        byte[] bArr = new byte[size];
        j(0, 0, size, bArr);
        return bArr;
    }

    public String z() {
        return new String(y(), "UTF-8");
    }
}
