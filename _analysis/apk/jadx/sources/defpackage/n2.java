package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class n2 extends AbstractCollection implements List {
    public final Object D;
    public Collection E;
    public final n2 F;
    public final Collection G;
    public final /* synthetic */ w07 H;
    public final /* synthetic */ w07 I;

    public n2(w07 w07Var, Object obj, List list, n2 n2Var) {
        this.I = w07Var;
        this.H = w07Var;
        this.D = obj;
        this.E = list;
        this.F = n2Var;
        this.G = n2Var == null ? null : n2Var.E;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        boolean zIsEmpty = this.E.isEmpty();
        boolean zAdd = this.E.add(obj);
        if (zAdd) {
            this.H.H++;
            if (zIsEmpty) {
                e();
            }
        }
        return zAdd;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.E).addAll(i, collection);
        if (zAddAll) {
            this.I.H += this.E.size() - size;
            if (size == 0) {
                e();
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.E.clear();
        this.H.H -= size;
        h();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        f();
        return this.E.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        f();
        return this.E.containsAll(collection);
    }

    public final void e() {
        n2 n2Var = this.F;
        if (n2Var != null) {
            n2Var.e();
        } else {
            this.H.G.put(this.D, this.E);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        f();
        return this.E.equals(obj);
    }

    public final void f() {
        Collection collection;
        n2 n2Var = this.F;
        if (n2Var != null) {
            n2Var.f();
            if (n2Var.E != this.G) {
                fi3.e();
                return;
            }
            return;
        }
        if (!this.E.isEmpty() || (collection = (Collection) this.H.G.get(this.D)) == null) {
            return;
        }
        this.E = collection;
    }

    @Override // java.util.List
    public final Object get(int i) {
        f();
        return ((List) this.E).get(i);
    }

    public final void h() {
        n2 n2Var = this.F;
        if (n2Var != null) {
            n2Var.h();
        } else if (this.E.isEmpty()) {
            this.H.G.remove(this.D);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        f();
        return this.E.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        f();
        return ((List) this.E).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        f();
        return new e2(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        return ((List) this.E).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        f();
        return new m2(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        f();
        boolean zRemove = this.E.remove(obj);
        if (zRemove) {
            this.H.H--;
            h();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.E.removeAll(collection);
        if (zRemoveAll) {
            this.H.H += this.E.size() - size;
            h();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.E.retainAll(collection);
        if (zRetainAll) {
            this.H.H += this.E.size() - size;
            h();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        f();
        return ((List) this.E).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        f();
        return this.E.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        f();
        List listSubList = ((List) this.E).subList(i, i2);
        n2 n2Var = this.F;
        if (n2Var == null) {
            n2Var = this;
        }
        boolean z = listSubList instanceof RandomAccess;
        w07 w07Var = this.I;
        Object obj = this.D;
        return z ? new j2(w07Var, obj, listSubList, n2Var) : new n2(w07Var, obj, listSubList, n2Var);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        return this.E.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        f();
        return new m2(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        f();
        Object objRemove = ((List) this.E).remove(i);
        this.I.H--;
        h();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        f();
        boolean zIsEmpty = this.E.isEmpty();
        ((List) this.E).add(i, obj);
        this.I.H++;
        if (zIsEmpty) {
            e();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.E.addAll(collection);
        if (zAddAll) {
            this.H.H += this.E.size() - size;
            if (size == 0) {
                e();
            }
        }
        return zAddAll;
    }
}
