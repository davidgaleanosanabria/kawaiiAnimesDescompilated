package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tr8 extends g45 {
    public static final tr8 H = new tr8(0, new Object[0]);
    public final transient Object[] F;
    public final transient int G;

    public tr8(int i, Object[] objArr) {
        this.F = objArr;
        this.G = i;
    }

    @Override // defpackage.g45, defpackage.v35
    public final int f(int i, Object[] objArr) {
        Object[] objArr2 = this.F;
        int i2 = this.G;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        i6c.s(i, this.G);
        Object obj = this.F[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.v35
    public final Object[] h() {
        return this.F;
    }

    @Override // defpackage.v35
    public final int j() {
        return this.G;
    }

    @Override // defpackage.v35
    public final int l() {
        return 0;
    }

    @Override // defpackage.v35
    public final boolean n() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.G;
    }
}
