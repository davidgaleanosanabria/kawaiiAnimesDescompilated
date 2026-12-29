package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class er9 extends k45 {
    public final transient Object G;

    public er9(Object obj) {
        obj.getClass();
        this.G = obj;
    }

    @Override // defpackage.v35, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.G.equals(obj);
    }

    @Override // defpackage.k45, defpackage.v35
    public final g45 e() {
        return g45.B(this.G);
    }

    @Override // defpackage.v35
    public final int f(int i, Object[] objArr) {
        objArr[i] = this.G;
        return i + 1;
    }

    @Override // defpackage.k45, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.G.hashCode();
    }

    @Override // defpackage.v35
    public final boolean n() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: q */
    public final ecb iterator() {
        return new fe5(this.G);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.G.toString() + s1.END_LIST;
    }
}
