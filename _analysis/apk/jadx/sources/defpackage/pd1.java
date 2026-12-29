package defpackage;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class pd1 extends OutputStream {
    public static final byte[] I = new byte[0];
    public int F;
    public int H;
    public final short D = 128;
    public final ArrayList E = new ArrayList();
    public byte[] G = new byte[128];

    public final void b(int i) {
        this.E.add(new bc6(this.G));
        int length = this.F + this.G.length;
        this.F = length;
        this.G = new byte[Math.max((int) this.D, Math.max(i, length >>> 1))];
        this.H = 0;
    }

    public final void d() {
        int i = this.H;
        byte[] bArr = this.G;
        int length = bArr.length;
        ArrayList arrayList = this.E;
        if (i >= length) {
            arrayList.add(new bc6(bArr));
            this.G = I;
        } else if (i > 0) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i));
            arrayList.add(new bc6(bArr2));
        }
        this.F += this.H;
        this.H = 0;
    }

    public final synchronized rd1 e() {
        ArrayList arrayList;
        d();
        arrayList = this.E;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((rd1) it.next());
            }
            arrayList = arrayList2;
        }
        return arrayList.isEmpty() ? rd1.D : rd1.e(arrayList.iterator(), arrayList.size());
    }

    public final String toString() {
        int i;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i = this.F + this.H;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.G;
        int length = bArr2.length;
        int i3 = this.H;
        if (i2 <= length - i3) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.H += i2;
        } else {
            int length2 = bArr2.length - i3;
            System.arraycopy(bArr, i, bArr2, i3, length2);
            int i4 = i2 - length2;
            b(i4);
            System.arraycopy(bArr, i + length2, this.G, 0, i4);
            this.H = i4;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i) {
        if (this.H == this.G.length) {
            b(1);
        }
        byte[] bArr = this.G;
        int i2 = this.H;
        this.H = i2 + 1;
        bArr[i2] = (byte) i;
    }
}
