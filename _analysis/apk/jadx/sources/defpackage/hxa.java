package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hxa extends fxa {
    public final vs7 G;

    public hxa(vs7 vs7Var) {
        this.G = vs7Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.F;
        this.F = i + 2;
        Object[] objArr = this.D;
        return new g27(this.G, objArr[i], objArr[i + 1]);
    }
}
