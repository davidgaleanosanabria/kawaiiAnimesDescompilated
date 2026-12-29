package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hd1 extends nd1 {
    public final int H;
    public final int I;

    public hd1(byte[] bArr, int i, int i2) {
        super(bArr);
        qd1.f(i, i + i2, bArr.length);
        this.H = i;
        this.I = i2;
    }

    @Override // defpackage.nd1, defpackage.qd1
    public final byte e(int i) {
        int i2 = this.I;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.G[this.H + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dl4.g(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(ll7.i(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.nd1, defpackage.qd1
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.G, this.H, bArr, 0, i);
    }

    @Override // defpackage.nd1
    public final int s() {
        return this.H;
    }

    @Override // defpackage.nd1, defpackage.qd1
    public final int size() {
        return this.I;
    }

    @Override // defpackage.nd1
    public final byte u(int i) {
        return this.G[this.H + i];
    }
}
