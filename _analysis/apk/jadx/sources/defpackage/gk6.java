package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class gk6 implements Map.Entry, mm5 {
    public final /* synthetic */ byte D;
    public final Object E;
    public final Object F;

    public /* synthetic */ gk6(Object obj, Object obj2, byte b) {
        this.D = b;
        this.E = obj;
        this.F = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        switch (this.D) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && vc5.c(entry.getKey(), this.E) && vc5.c(entry.getValue(), getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.D) {
            case 0:
                break;
        }
        return this.E;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.D) {
            case 0:
                break;
        }
        return this.F;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        switch (this.D) {
            case 0:
                Object obj = this.E;
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return iHashCode ^ (value != null ? value.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.D) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public final String toString() {
        switch (this.D) {
            case 0:
                return this.E + "=" + getValue();
            default:
                return super.toString();
        }
    }
}
