package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w36 implements x0a {
    public final byte D;
    public final short E;
    public final sp7 F;
    public int G;

    /* JADX WARN: Multi-variable type inference failed */
    public w36(int i, int i2, int i3) {
        this.D = i2;
        this.E = i3;
        int i4 = (i / i2) * i2;
        this.F = new sp7(uc5.X(Math.max(i4 - i3, 0), i4 + i2 + i3), zf7.I);
        this.G = i;
    }

    public final void b(int i) {
        if (i != this.G) {
            this.G = i;
            byte b = this.D;
            int i2 = (i / b) * b;
            short s = this.E;
            this.F.setValue(uc5.X(Math.max(i2 - s, 0), i2 + b + s));
        }
    }

    @Override // defpackage.x0a
    public final Object getValue() {
        return (ha5) this.F.getValue();
    }
}
