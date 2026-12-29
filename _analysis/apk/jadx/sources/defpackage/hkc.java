package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hkc extends ecb {
    public final Object E;
    public boolean F;

    public hkc(Object obj) {
        super((byte) 3);
        this.E = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.F;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.F) {
            l24.f();
            return null;
        }
        this.F = true;
        return this.E;
    }
}
