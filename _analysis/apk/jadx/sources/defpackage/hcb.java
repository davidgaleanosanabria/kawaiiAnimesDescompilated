package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hcb extends AbstractList implements a66, RandomAccess {
    public final w56 D;

    public hcb(w56 w56Var) {
        this.D = w56Var;
    }

    @Override // defpackage.a66
    public final List b() {
        return Collections.unmodifiableList(this.D.E);
    }

    @Override // defpackage.a66
    public final Object g(int i) {
        return this.D.E.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.D.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        gcb gcbVar = new gcb((byte) 0);
        gcbVar.E = this.D.iterator();
        return gcbVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        fcb fcbVar = new fcb((byte) 0);
        fcbVar.E = this.D.listIterator(i);
        return fcbVar;
    }

    @Override // defpackage.a66
    public final void o(qd1 qd1Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.D.E.size();
    }

    @Override // defpackage.a66
    public final a66 c() {
        return this;
    }
}
