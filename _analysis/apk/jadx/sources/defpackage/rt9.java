package defpackage;

import java.util.AbstractMap;
import java.util.AbstractSet;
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
public final class rt9 extends AbstractMap {
    public static final /* synthetic */ int J = 0;
    public final byte D;
    public List E = Collections.EMPTY_LIST;
    public Map F;
    public boolean G;
    public volatile cj0 H;
    public Map I;

    /* JADX WARN: Multi-variable type inference failed */
    public rt9(int i) {
        this.D = i;
        Map map = Collections.EMPTY_MAP;
        this.F = map;
        this.I = map;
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
                iCompareTo = comparable.compareTo(((tt9) this.E.get(i3)).D);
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
            int iCompareTo2 = comparable.compareTo(((tt9) this.E.get(i4)).D);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((tt9) this.E.get(i3)).D);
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

    public final Map.Entry c(int i) {
        return (Map.Entry) this.E.get(i);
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

    public final Iterable d() {
        return this.F.isEmpty() ? c6c.e : this.F.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.F.isEmpty() && !(this.F instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.F = treeMap;
            this.I = treeMap.descendingMap();
        }
        return (SortedMap) this.F;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.H == null) {
            this.H = new cj0(this, (byte) 1);
        }
        return this.H;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt9)) {
            return super.equals(obj);
        }
        rt9 rt9Var = (rt9) obj;
        int size = size();
        if (size == rt9Var.size()) {
            int size2 = this.E.size();
            if (size2 != rt9Var.E.size()) {
                return ((AbstractSet) entrySet()).equals(rt9Var.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (c(i).equals(rt9Var.c(i))) {
                }
            }
            if (size2 != size) {
                return this.F.equals(rt9Var.F);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((tt9) this.E.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.E.isEmpty();
        byte b = this.D;
        if (zIsEmpty && !(this.E instanceof ArrayList)) {
            this.E = new ArrayList(b);
        }
        int i = -(iA + 1);
        if (i >= b) {
            return e().put(comparable, obj);
        }
        if (this.E.size() == b) {
            tt9 tt9Var = (tt9) this.E.remove(b - 1);
            e().put(tt9Var.D, tt9Var.E);
        }
        this.E.add(i, new tt9(this, comparable, obj));
        return null;
    }

    public final Object g(int i) {
        b();
        Object obj = ((tt9) this.E.remove(i)).E;
        if (!this.F.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.E;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new tt9(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((tt9) this.E.get(iA)).E : this.F.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.E.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((tt9) this.E.get(i)).hashCode();
        }
        return this.F.size() > 0 ? this.F.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return g(iA);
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
