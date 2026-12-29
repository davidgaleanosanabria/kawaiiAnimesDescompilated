package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w29 implements Iterable {
    public t29 D;
    public t29 E;
    public final WeakHashMap F = new WeakHashMap();
    public int G = 0;

    public final Object e(Object obj, Object obj2) {
        for (t29 t29Var = this.D; t29Var != null; t29Var = t29Var.F) {
            if (t29Var.D.equals(obj)) {
                return t29Var.E;
            }
        }
        t29 t29Var2 = new t29(obj, obj2);
        this.G++;
        t29 t29Var3 = this.E;
        if (t29Var3 == null) {
            this.D = t29Var2;
            this.E = t29Var2;
            return null;
        }
        t29Var3.F = t29Var2;
        t29Var2.G = t29Var3;
        this.E = t29Var2;
        return null;
    }

    public final boolean equals(Object obj) {
        s29 s29Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w29)) {
            return false;
        }
        w29 w29Var = (w29) obj;
        if (this.G != w29Var.G) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = w29Var.iterator();
        while (true) {
            s29Var = (s29) it;
            if (!s29Var.hasNext()) {
                break;
            }
            s29 s29Var2 = (s29) it2;
            if (!s29Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) s29Var.next();
            Object next = s29Var2.next();
            if (entry == null) {
                if (next != null) {
                    return false;
                }
            } else if (!entry.equals(next)) {
                return false;
            }
        }
        return (s29Var.hasNext() || ((s29) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            s29 s29Var = (s29) it;
            if (!s29Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) s29Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        t29 t29Var = this.D;
        t29 t29Var2 = this.E;
        s29 s29Var = new s29();
        s29Var.D = t29Var2;
        s29Var.E = t29Var;
        this.F.put(s29Var, Boolean.FALSE);
        return s29Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            s29 s29Var = (s29) it;
            if (!s29Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) s29Var.next()).toString());
            if (s29Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
