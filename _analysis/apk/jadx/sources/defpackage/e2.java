package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class e2 implements Iterator {
    public final /* synthetic */ byte D = 0;
    public final Iterator E;
    public Object F;
    public final /* synthetic */ Object G;

    public e2(n2 n2Var) {
        this.G = n2Var;
        Collection collection = n2Var.E;
        this.F = collection;
        this.E = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public final void a() {
        n2 n2Var = (n2) this.G;
        n2Var.f();
        if (n2Var.E == ((Collection) this.F)) {
            return;
        }
        fi3.e();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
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
                Map.Entry entry = (Map.Entry) it.next();
                this.F = (Collection) entry.getValue();
                return ((f2) this.G).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.F = entry2;
                return entry2.getKey();
            default:
                a();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.D;
        Object obj = this.G;
        Iterator it = this.E;
        switch (b) {
            case 0:
                i6c.y("no calls to next() since the last call to remove()", ((Collection) this.F) != null);
                it.remove();
                ((f2) obj).G.H -= ((Collection) this.F).size();
                ((Collection) this.F).clear();
                this.F = null;
                break;
            case 1:
                i6c.y("no calls to next() since the last call to remove()", ((Map.Entry) this.F) != null);
                Collection collection = (Collection) ((Map.Entry) this.F).getValue();
                it.remove();
                ((g2) obj).E.H -= collection.size();
                collection.clear();
                this.F = null;
                break;
            default:
                it.remove();
                n2 n2Var = (n2) obj;
                n2Var.H.H--;
                n2Var.h();
                break;
        }
    }

    public e2(n2 n2Var, ListIterator listIterator) {
        this.G = n2Var;
        this.F = n2Var.E;
        this.E = listIterator;
    }

    public e2(g2 g2Var, Iterator it) {
        this.E = it;
        this.G = g2Var;
    }

    public e2(f2 f2Var) {
        this.G = f2Var;
        this.E = f2Var.F.entrySet().iterator();
    }
}
