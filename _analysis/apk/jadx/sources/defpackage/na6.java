package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class na6 extends w2 implements RandomAccess, Serializable {
    public static final na6 G;
    public Object[] D;
    public int E;
    public boolean F;

    static {
        na6 na6Var = new na6(0);
        na6Var.F = true;
        G = na6Var;
    }

    public na6(int i) {
        if (i >= 0) {
            this.D = new Object[i];
        } else {
            fi3.j("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        n();
        int i2 = this.E;
        if (i < 0 || i > i2) {
            fi3.m(ll7.i(i, i2, "index: ", ", size: "));
            return;
        }
        ((AbstractList) this).modCount++;
        q(i, 1);
        this.D[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        n();
        int i2 = this.E;
        if (i < 0 || i > i2) {
            fi3.m(ll7.i(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        j(i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        n();
        u(0, this.E);
    }

    @Override // defpackage.w2
    public final int e() {
        return this.E;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.D;
            int i = this.E;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (vc5.c(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.w2
    public final Object f(int i) {
        n();
        int i2 = this.E;
        if (i >= 0 && i < i2) {
            return s(i);
        }
        fi3.m(ll7.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.E;
        if (i >= 0 && i < i2) {
            return this.D[i];
        }
        fi3.m(ll7.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.D;
        int i = this.E;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.E; i++) {
            if (vc5.c(this.D[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.E == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        q(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.D[i + i3] = it.next();
        }
    }

    public final void l(int i, Object obj) {
        ((AbstractList) this).modCount++;
        q(i, 1);
        this.D[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.E - 1; i >= 0; i--) {
            if (vc5.c(this.D[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.E;
        if (i >= 0 && i <= i2) {
            return new dp4(this, i);
        }
        fi3.m(ll7.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void n() {
        if (this.F) {
            nb9.r();
        }
    }

    public final void q(int i, int i2) {
        int i3 = this.E + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArrCopyOf = this.D;
        if (i3 > objArrCopyOf.length) {
            int length = objArrCopyOf.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            this.D = objArrCopyOf;
        }
        oj0.V(i + i2, i, this.E, objArrCopyOf, objArrCopyOf);
        this.E += i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        n();
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        f(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        n();
        return w(0, this.E, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        n();
        return w(0, this.E, collection, true) > 0;
    }

    public final Object s(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.D;
        Object obj = objArr[i];
        oj0.V(i, i + 1, this.E, objArr, objArr);
        Object[] objArr2 = this.D;
        int i2 = this.E - 1;
        objArr2.getClass();
        objArr2[i2] = null;
        this.E--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        n();
        int i2 = this.E;
        if (i < 0 || i >= i2) {
            fi3.m(ll7.i(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.D;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        qh0.m(i, i2, this.E);
        return new ma6(this.D, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.E;
        Object[] objArr2 = this.D;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        oj0.V(0, 0, i, objArr2, objArr);
        int i2 = this.E;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return nn0.A(this.D, 0, this.E, this);
    }

    public final void u(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.D;
        oj0.V(i, i + i2, this.E, objArr, objArr);
        Object[] objArr2 = this.D;
        int i3 = this.E;
        nn0.v(objArr2, i3 - i2, i3);
        this.E -= i2;
    }

    public final int w(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.D;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.D;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        oj0.V(i + i4, i2 + i, this.E, objArr, objArr);
        Object[] objArr3 = this.D;
        int i7 = this.E;
        nn0.v(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.E -= i6;
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        n();
        int i = this.E;
        ((AbstractList) this).modCount++;
        q(i, 1);
        this.D[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return oj0.b0(this.D, 0, this.E);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        n();
        int size = collection.size();
        j(this.E, collection, size);
        return size > 0;
    }
}
