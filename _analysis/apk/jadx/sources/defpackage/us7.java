package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class us7 extends x2 {
    public final /* synthetic */ byte D;
    public final ss7 E;

    public /* synthetic */ us7(ss7 ss7Var, byte b) {
        this.D = b;
        this.E = ss7Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.D) {
            case 0:
                this.E.clear();
                break;
            default:
                this.E.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.D) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                ss7 ss7Var = this.E;
                Object obj2 = ss7Var.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && ss7Var.containsKey(entry.getKey());
            default:
                return this.E.containsKey(obj);
        }
    }

    @Override // defpackage.x2
    public final int e() {
        switch (this.D) {
            case 0:
                break;
        }
        return this.E.I;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.D;
        ss7 ss7Var = this.E;
        switch (b) {
            case 0:
                return new vs7(ss7Var);
            default:
                fxa[] fxaVarArr = new fxa[8];
                for (int i = 0; i < 8; i++) {
                    fxaVarArr[i] = new gxa((byte) 1);
                }
                return new ws7(ss7Var, fxaVarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.D) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.E.remove(entry.getKey(), entry.getValue());
            default:
                ss7 ss7Var = this.E;
                if (!ss7Var.containsKey(obj)) {
                    return false;
                }
                ss7Var.remove(obj);
                return true;
        }
    }
}
