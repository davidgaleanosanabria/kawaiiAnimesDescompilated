package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yb6 extends jva implements ListIterator {
    public final /* synthetic */ byte E;
    public final /* synthetic */ AbstractList F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb6(AbstractList abstractList, ListIterator listIterator, byte b) {
        super(listIterator);
        this.E = b;
        this.F = abstractList;
    }

    @Override // defpackage.jva
    public final Object a(Object obj) {
        byte b = this.E;
        AbstractList abstractList = this.F;
        switch (b) {
            case 0:
                return ((zb6) abstractList).E.apply(obj);
            default:
                return ((ac6) abstractList).E.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.D).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.D).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.D).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.D).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
