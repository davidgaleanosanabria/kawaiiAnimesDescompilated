package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c2 implements Iterator {
    public final Iterator D;
    public Object E = null;
    public Collection F = null;
    public Iterator G = ee5.D;
    public final /* synthetic */ w07 H;

    public c2(w07 w07Var) {
        this.H = w07Var;
        this.D = w07Var.G.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.D.hasNext() || this.G.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.G.hasNext()) {
            Map.Entry entry = (Map.Entry) this.D.next();
            this.E = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.F = collection;
            this.G = collection.iterator();
        }
        return this.G.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.G.remove();
        Collection collection = this.F;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.D.remove();
        }
        this.H.H--;
    }
}
