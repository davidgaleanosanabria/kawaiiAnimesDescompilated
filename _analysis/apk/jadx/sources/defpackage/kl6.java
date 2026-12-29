package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kl6 implements Map, mm5 {
    public final z27 D;
    public po3 E;
    public po3 F;
    public m7a G;

    public kl6(z27 z27Var) {
        this.D = z27Var;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.D.c(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.D.d(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        po3 po3Var = this.E;
        if (po3Var != null) {
            return po3Var;
        }
        po3 po3Var2 = new po3(this.D, (byte) 0);
        this.E = po3Var2;
        return po3Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kl6.class != obj.getClass()) {
            return false;
        }
        return this.D.equals(((kl6) obj).D);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.D.g(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.D.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.D.i();
    }

    @Override // java.util.Map
    public final Set keySet() {
        po3 po3Var = this.F;
        if (po3Var != null) {
            return po3Var;
        }
        po3 po3Var2 = new po3(this.D, (byte) 1);
        this.F = po3Var2;
        return po3Var2;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.D.e;
    }

    public final String toString() {
        return this.D.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        m7a m7aVar = this.G;
        if (m7aVar != null) {
            return m7aVar;
        }
        m7a m7aVar2 = new m7a(this.D);
        this.G = m7aVar2;
        return m7aVar2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
