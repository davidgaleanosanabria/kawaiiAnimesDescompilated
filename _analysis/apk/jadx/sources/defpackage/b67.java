package defpackage;

import defpackage.q67;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@of9(with = c67.class)
public final class b67<T extends q67> implements List<T>, o1a, RandomAccess, om5 {
    public static final a67 Companion = new a67();
    public final dw9 D;

    public b67(q67... q67VarArr) {
        Object[] objArrCopyOf = Arrays.copyOf(q67VarArr, q67VarArr.length);
        dw9 dw9Var = new dw9();
        dw9Var.addAll(oj0.F0(objArrCopyOf));
        this(dw9Var);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        return this.D.add((q67) obj);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.D.addAll(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.D.clear();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof q67)) {
            return false;
        }
        return this.D.contains((q67) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.D.containsAll(collection);
    }

    @Override // defpackage.o1a
    public final q1a e() {
        return this.D.D;
    }

    @Override // defpackage.o1a
    public final q1a f(q1a q1aVar, q1a q1aVar2, q1a q1aVar3) {
        this.D.getClass();
        return null;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (q67) this.D.get(i);
    }

    @Override // defpackage.o1a
    public final void h(q1a q1aVar) {
        dw9 dw9Var = this.D;
        q1aVar.b = dw9Var.D;
        dw9Var.D = (e1a) q1aVar;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof q67)) {
            return -1;
        }
        return this.D.indexOf((q67) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.D.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.D.listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof q67)) {
            return -1;
        }
        return this.D.lastIndexOf((q67) obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        dw9 dw9Var = this.D;
        dw9Var.getClass();
        return new d1a(dw9Var, i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof q67)) {
            return false;
        }
        return this.D.remove((q67) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.D.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.D.retainAll(collection);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        return (q67) this.D.set(i, (q67) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.D.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return this.D.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return y28.H(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return y28.I(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return this.D.addAll(collection);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.D.add(i, (q67) obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.D.listIterator();
    }

    @Override // java.util.List
    public final Object remove(int i) {
        return (q67) this.D.remove(i);
    }

    public b67(dw9 dw9Var) {
        this.D = dw9Var;
    }
}
