package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class as8 extends k45 {
    public static final Object[] L;
    public static final as8 M;
    public final transient Object[] G;
    public final transient int H;
    public final transient Object[] I;
    public final transient int J;
    public final transient int K;

    static {
        Object[] objArr = new Object[0];
        L = objArr;
        M = new as8(0, 0, 0, objArr, objArr);
    }

    public as8(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.G = objArr;
        this.H = i;
        this.I = objArr2;
        this.J = i2;
        this.K = i3;
    }

    @Override // defpackage.v35, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.I;
            if (objArr.length != 0) {
                int iH = kg2.H(obj);
                while (true) {
                    int i = iH & this.J;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iH = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.v35
    public final int f(int i, Object[] objArr) {
        Object[] objArr2 = this.G;
        int i2 = this.K;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.v35
    public final Object[] h() {
        return this.G;
    }

    @Override // defpackage.k45, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.H;
    }

    @Override // defpackage.v35
    public final int j() {
        return this.K;
    }

    @Override // defpackage.v35
    public final int l() {
        return 0;
    }

    @Override // defpackage.v35
    public final boolean n() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final ecb iterator() {
        return e().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.K;
    }

    @Override // defpackage.k45
    public final g45 x() {
        return g45.s(this.K, this.G);
    }
}
