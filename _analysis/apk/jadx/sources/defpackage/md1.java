package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class md1 extends ud1 {
    public final byte[] G;

    public md1(byte[] bArr) {
        this.D = 0;
        bArr.getClass();
        this.G = bArr;
    }

    @Override // defpackage.ud1
    public byte e(int i) {
        return this.G[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ud1) || size() != ((ud1) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof md1)) {
            return obj.equals(this);
        }
        md1 md1Var = (md1) obj;
        int i = this.D;
        int i2 = md1Var.D;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > md1Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > md1Var.size()) {
            StringBuilder sbR = dl4.r(size, "Ran off end of other: 0, ", ", ");
            sbR.append(md1Var.size());
            throw new IllegalArgumentException(sbR.toString());
        }
        byte[] bArr = md1Var.G;
        int iN = n() + size;
        int iN2 = n();
        int iN3 = md1Var.n();
        while (iN2 < iN) {
            if (this.G[iN2] != bArr[iN3]) {
                return false;
            }
            iN2++;
            iN3++;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new fd1(this);
    }

    @Override // defpackage.ud1
    public void j(int i, byte[] bArr) {
        System.arraycopy(this.G, 0, bArr, 0, i);
    }

    public int n() {
        return 0;
    }

    public byte q(int i) {
        return this.G[i];
    }

    @Override // defpackage.ud1
    public int size() {
        return this.G.length;
    }
}
