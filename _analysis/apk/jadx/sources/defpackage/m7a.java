package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m7a implements Collection, mm5 {
    public final /* synthetic */ byte D;
    public final Object E;

    public m7a() {
        this.D = (byte) 0;
        this.E = ql7.a();
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.D) {
            case 0:
                return ((p27) this.E).a(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.D) {
            case 0:
                ((p27) this.E).b();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.D;
        Object obj2 = this.E;
        switch (b) {
            case 0:
                return ((p27) obj2).c(obj);
            default:
                return ((z27) obj2).d(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!((p27) obj).c(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                collection.getClass();
                Collection collection2 = collection;
                if (!collection2.isEmpty()) {
                    Iterator it2 = collection2.iterator();
                    while (it2.hasNext()) {
                        if (!((z27) obj).d(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                return ((p27) obj).g == 0;
            default:
                return ((z27) obj).i();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.D) {
            case 0:
                return new zg4(new r27((p27) this.E));
            default:
                return m61.v(new oo3(this, null, (byte) 3));
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.D) {
            case 0:
                return ((p27) this.E).h(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.D) {
            case 0:
                return ((p27) this.E).h(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.D) {
            case 0:
                return ((p27) this.E).j(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final int size() {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                return ((p27) obj).g;
            default:
                return ((z27) obj).e;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.D) {
            case 0:
                break;
            default:
                objArr.getClass();
                break;
        }
        return y28.I(this, objArr);
    }

    public m7a(z27 z27Var) {
        this.D = (byte) 1;
        this.E = z27Var;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.D) {
            case 0:
                break;
        }
        return y28.H(this);
    }
}
