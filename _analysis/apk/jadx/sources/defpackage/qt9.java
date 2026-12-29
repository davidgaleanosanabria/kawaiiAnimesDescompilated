package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qt9 extends AbstractMap {
    public static final /* synthetic */ int I = 0;
    public final byte D;
    public List E = Collections.EMPTY_LIST;
    public Map F = Collections.EMPTY_MAP;
    public boolean G;
    public volatile cj0 H;

    /* JADX WARN: Multi-variable type inference failed */
    public qt9(int i) {
        this.D = i;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.E.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((ut9) this.E.get(i3)).D);
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((ut9) this.E.get(i4)).D);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((ut9) this.E.get(i3)).D);
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    public final void b() {
        if (this.G) {
            nb9.r();
        }
    }

    public final Iterable c() {
        return this.F.isEmpty() ? z3c.d : this.F.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.E.isEmpty()) {
            this.E.clear();
        }
        if (this.F.isEmpty()) {
            return;
        }
        this.F.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.F.containsKey(comparable);
    }

    public final SortedMap d() {
        b();
        if (this.F.isEmpty() && !(this.F instanceof TreeMap)) {
            this.F = new TreeMap();
        }
        return (SortedMap) this.F;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((ut9) this.E.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.E.isEmpty();
        byte b = this.D;
        if (zIsEmpty && !(this.E instanceof ArrayList)) {
            this.E = new ArrayList(b);
        }
        int i = -(iA + 1);
        if (i >= b) {
            return d().put(comparable, obj);
        }
        if (this.E.size() == b) {
            ut9 ut9Var = (ut9) this.E.remove(b - 1);
            d().put(ut9Var.D, ut9Var.E);
        }
        this.E.add(i, new ut9(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.H == null) {
            this.H = new cj0(this, (byte) 2);
        }
        return this.H;
    }

    public final Object f(int i) {
        b();
        Object obj = ((ut9) this.E.remove(i)).E;
        if (!this.F.isEmpty()) {
            Iterator it = d().entrySet().iterator();
            List list = this.E;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new ut9(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((ut9) this.E.get(iA)).E : this.F.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return f(iA);
        }
        if (this.F.isEmpty()) {
            return null;
        }
        return this.F.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.F.size() + this.E.size();
    }
}
