package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tc7 implements Iterator, mm5 {
    public final /* synthetic */ byte D = 0;
    public final Iterator E;
    public Object F;

    public tc7(qva qvaVar) {
        this.F = qvaVar;
        this.E = qvaVar.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.D) {
            case 0:
                break;
        }
        return this.E.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.D;
        Iterator it = this.E;
        switch (b) {
            case 0:
                Object next = it.next();
                this.F = next;
                next.getClass();
                return next;
            default:
                return ((qva) this.F).b.invoke(it.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.D) {
            case 0:
                this.E.remove();
                Object obj = this.F;
                if (obj instanceof ac7) {
                    ac7 ac7Var = obj instanceof ac7 ? (ac7) obj : null;
                    if (ac7Var != null) {
                        ac7Var.K();
                        return;
                    }
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public tc7(Iterator it) {
        it.getClass();
        this.E = it;
    }
}
