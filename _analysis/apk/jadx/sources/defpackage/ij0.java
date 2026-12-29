package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ij0 extends wp9 implements Map {
    public cj0 G;
    public ej0 H;
    public gj0 I;

    @Override // java.util.Map
    public final Set entrySet() {
        cj0 cj0Var = this.G;
        if (cj0Var != null) {
            return cj0Var;
        }
        cj0 cj0Var2 = new cj0(this, (byte) 0);
        this.G = cj0Var2;
        return cj0Var2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i = this.F;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.F;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ej0 ej0Var = this.H;
        if (ej0Var != null) {
            return ej0Var;
        }
        ej0 ej0Var2 = new ej0(this);
        this.H = ej0Var2;
        return ej0Var2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.F;
        int i = this.F;
        int[] iArr = this.D;
        if (iArr.length < size) {
            this.D = Arrays.copyOf(iArr, size);
            this.E = Arrays.copyOf(this.E, size << 1);
        }
        if (this.F != i) {
            fi3.e();
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        gj0 gj0Var = this.I;
        if (gj0Var != null) {
            return gj0Var;
        }
        gj0 gj0Var2 = new gj0(this);
        this.I = gj0Var2;
        return gj0Var2;
    }
}
