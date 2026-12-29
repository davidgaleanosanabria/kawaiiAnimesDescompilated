package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wxb extends yk8 implements Serializable {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;

    @Override // defpackage.yk8
    public final int a(int i) {
        return (c() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.yk8
    public final int c() {
        int i = this.E;
        int i2 = i ^ (i >>> 2);
        this.E = this.F;
        this.F = this.G;
        this.G = this.H;
        int i3 = this.I;
        this.H = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.I = i4;
        int i5 = this.J + 362437;
        this.J = i5;
        return i4 + i5;
    }
}
