package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m2 extends e2 implements ListIterator {
    public final /* synthetic */ n2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(n2 n2Var, int i) {
        super(n2Var, ((List) n2Var.E).listIterator(i));
        this.H = n2Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        n2 n2Var = this.H;
        boolean zIsEmpty = n2Var.isEmpty();
        b().add(obj);
        n2Var.I.H++;
        if (zIsEmpty) {
            n2Var.e();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.E;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(n2 n2Var) {
        super(n2Var);
        this.H = n2Var;
    }
}
