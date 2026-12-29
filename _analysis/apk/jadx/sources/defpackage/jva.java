package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jva implements Iterator {
    public final Iterator D;

    public jva(Iterator it) {
        it.getClass();
        this.D = it;
    }

    public Object a(Object obj) {
        return ((Map.Entry) obj).getValue();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.D.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.D.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.D.remove();
    }
}
