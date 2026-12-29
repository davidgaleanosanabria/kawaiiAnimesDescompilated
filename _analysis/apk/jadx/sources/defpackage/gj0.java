package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gj0 implements Collection {
    public final /* synthetic */ ij0 D;

    public gj0(ij0 ij0Var) {
        this.D = ij0Var;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.D.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.D.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.D.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new dj0(this.D, (byte) 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        ij0 ij0Var = this.D;
        int iA = ij0Var.a(obj);
        if (iA < 0) {
            return false;
        }
        ij0Var.f(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        ij0 ij0Var = this.D;
        int i = ij0Var.F;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(ij0Var.h(i2))) {
                ij0Var.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        ij0 ij0Var = this.D;
        int i = ij0Var.F;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(ij0Var.h(i2))) {
                ij0Var.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.D.F;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        ij0 ij0Var = this.D;
        int i = ij0Var.F;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = ij0Var.h(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        ij0 ij0Var = this.D;
        int i = ij0Var.F;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = ij0Var.h(i2);
        }
        return objArr;
    }
}
