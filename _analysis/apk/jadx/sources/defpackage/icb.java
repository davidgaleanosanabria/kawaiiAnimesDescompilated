package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class icb extends AbstractList implements RandomAccess, b66 {
    public final x56 D;

    public icb(x56 x56Var) {
        this.D = x56Var;
    }

    @Override // defpackage.b66
    public final List b() {
        return Collections.unmodifiableList(this.D.D);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.D.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        gcb gcbVar = new gcb((byte) 1);
        gcbVar.E = this.D.iterator();
        return gcbVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        fcb fcbVar = new fcb((byte) 1);
        fcbVar.E = this.D.listIterator(i);
        return fcbVar;
    }

    @Override // defpackage.b66
    public final rd1 r(int i) {
        return this.D.r(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.D.size();
    }

    @Override // defpackage.b66
    public final void t(bc6 bc6Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.b66
    public final icb c() {
        return this;
    }
}
