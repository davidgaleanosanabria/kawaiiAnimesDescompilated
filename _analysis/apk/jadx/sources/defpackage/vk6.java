package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vk6 extends AbstractSet {
    public final /* synthetic */ byte D;
    public final /* synthetic */ jl6 E;

    public /* synthetic */ vk6(jl6 jl6Var, byte b) {
        this.D = b;
        this.E = jl6Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.D;
        jl6 jl6Var = this.E;
        switch (b) {
            case 0:
                jl6Var.clear();
                break;
            default:
                jl6Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        Object obj2;
        boolean zEquals;
        byte b = this.D;
        jl6 jl6Var = this.E;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = jl6Var.get(key)) == null) {
                    return false;
                }
                jl6Var.I.getClass();
                Object value = entry.getValue();
                if (value == obj2) {
                    zEquals = true;
                } else {
                    zEquals = value != null ? value.equals(obj2) : false;
                }
                return zEquals;
            default:
                return jl6Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.D;
        jl6 jl6Var = this.E;
        switch (b) {
            case 0:
                break;
        }
        return jl6Var.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.D;
        jl6 jl6Var = this.E;
        switch (b) {
            case 0:
                return new uk6(jl6Var, (byte) 0);
            default:
                return new uk6(jl6Var, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        byte b = this.D;
        jl6 jl6Var = this.E;
        switch (b) {
            case 0:
                return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && jl6Var.remove(key, entry.getValue());
            default:
                return jl6Var.remove(obj) != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.D;
        jl6 jl6Var = this.E;
        switch (b) {
            case 0:
                break;
        }
        return jl6Var.size();
    }
}
