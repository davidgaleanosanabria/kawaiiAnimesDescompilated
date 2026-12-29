package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class od1 extends ld1 {
    public final byte[] G;

    public od1(byte[] bArr) {
        bArr.getClass();
        this.G = bArr;
    }

    @Override // defpackage.ld1
    public final void h(int i, byte[] bArr) {
        System.arraycopy(this.G, 0, bArr, 0, i);
    }

    @Override // defpackage.ld1
    public final boolean j(ld1 ld1Var) {
        boolean z = ld1Var instanceof od1;
        byte[] bArr = this.G;
        if (z) {
            return Arrays.equals(bArr, ((od1) ld1Var).G);
        }
        if (!(ld1Var instanceof id1)) {
            return ld1Var.j(this);
        }
        int length = bArr.length;
        id1 id1Var = (id1) ld1Var;
        int i = id1Var.I;
        if (length > i) {
            throw new IllegalArgumentException("Length too large: " + length + bArr.length);
        }
        if (length > i) {
            fi3.j(ll7.i(length, i, "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (ld1Var instanceof od1) {
            return ld1.q(0, 0, length, bArr, ((od1) ld1Var).G);
        }
        return ld1.q(0, id1Var.H, length, bArr, id1Var.G);
    }

    @Override // defpackage.ld1
    public final byte l(int i) {
        return this.G[i];
    }

    @Override // defpackage.ld1
    public final int n(int i, int i2) {
        return vb5.b(i, 0, i2, this.G);
    }

    @Override // defpackage.ld1
    public final ld1 s(int i, int i2) {
        byte[] bArr = this.G;
        int iE = ld1.e(0, i2, bArr.length);
        return iE == 0 ? ld1.E : new id1(bArr, 0, iE);
    }

    @Override // defpackage.ld1
    public final int size() {
        return this.G.length;
    }

    @Override // defpackage.ld1
    public final void w(a30 a30Var) {
        byte[] bArr = this.G;
        a30Var.D(bArr, 0, bArr.length);
    }
}
