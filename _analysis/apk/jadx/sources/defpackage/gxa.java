package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gxa extends fxa {
    public final /* synthetic */ byte G;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.G) {
            case 0:
                int i = this.F;
                this.F = i + 2;
                Object[] objArr = this.D;
                return new gk6(objArr[i], objArr[i + 1], (byte) 0);
            case 1:
                int i2 = this.F;
                this.F = i2 + 2;
                return this.D[i2];
            default:
                int i3 = this.F;
                this.F = i3 + 2;
                return this.D[i3 + 1];
        }
    }
}
