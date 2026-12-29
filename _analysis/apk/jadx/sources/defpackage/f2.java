package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class f2 extends AbstractMap {
    public transient d2 D;
    public transient u2 E;
    public final transient Map F;
    public final /* synthetic */ w07 G;

    public f2(w07 w07Var, Map map) {
        this.G = w07Var;
        this.F = map;
    }

    public final w35 a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z = list instanceof RandomAccess;
        w07 w07Var = this.G;
        return new w35(key, z ? new j2(w07Var, key, list, null) : new n2(w07Var, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        w07 w07Var = this.G;
        if (this.F == w07Var.G) {
            w07Var.d();
            return;
        }
        e2 e2Var = new e2(this);
        while (e2Var.hasNext()) {
            e2Var.next();
            e2Var.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.F;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        d2 d2Var = this.D;
        if (d2Var != null) {
            return d2Var;
        }
        d2 d2Var2 = new d2(this);
        this.D = d2Var2;
        return d2Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.F.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.F;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z = list instanceof RandomAccess;
        w07 w07Var = this.G;
        return z ? new j2(w07Var, obj, list, null) : new n2(w07Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.F.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        w07 w07Var = this.G;
        Set set = w07Var.D;
        if (set != null) {
            return set;
        }
        Set setC = w07Var.c();
        w07Var.D = setC;
        return setC;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.F.remove(obj);
        if (collection == null) {
            return null;
        }
        w07 w07Var = this.G;
        Collection collectionE = w07Var.e();
        collectionE.addAll(collection);
        w07Var.H -= collection.size();
        collection.clear();
        return collectionE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.F.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.F.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        u2 u2Var = this.E;
        if (u2Var != null) {
            return u2Var;
        }
        u2 u2Var2 = new u2(this);
        this.E = u2Var2;
        return u2Var2;
    }
}
