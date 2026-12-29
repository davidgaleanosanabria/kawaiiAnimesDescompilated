package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class nd1 extends qd1 {
    public final byte[] G;

    public nd1(byte[] bArr) {
        this.D = 0;
        bArr.getClass();
        this.G = bArr;
    }

    @Override // defpackage.qd1
    public byte e(int i) {
        return this.G[i];
    }

    @Override // defpackage.qd1
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qd1) || size() != ((qd1) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof nd1)) {
            return obj.equals(this);
        }
        nd1 nd1Var = (nd1) obj;
        int i = this.D;
        int i2 = nd1Var.D;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > nd1Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > nd1Var.size()) {
            StringBuilder sbR = dl4.r(size, "Ran off end of other: 0, ", ", ");
            sbR.append(nd1Var.size());
            throw new IllegalArgumentException(sbR.toString());
        }
        byte[] bArr = nd1Var.G;
        int iS = s() + size;
        int iS2 = s();
        int iS3 = nd1Var.s();
        while (iS2 < iS) {
            if (this.G[iS2] != bArr[iS3]) {
                return false;
            }
            iS2++;
            iS3++;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new fd1(this);
    }

    @Override // defpackage.qd1
    public void l(int i, byte[] bArr) {
        System.arraycopy(this.G, 0, bArr, 0, i);
    }

    public int s() {
        return 0;
    }

    @Override // defpackage.qd1
    public int size() {
        return this.G.length;
    }

    public byte u(int i) {
        return this.G[i];
    }
}
