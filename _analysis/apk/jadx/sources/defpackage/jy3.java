package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jy3 implements Map.Entry, mm5 {
    public final a96 D;
    public final d96 E;
    public jy3 F;
    public jy3 G;
    public boolean H;

    public jy3(a96 a96Var, d96 d96Var) {
        this.D = a96Var;
        this.E = d96Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jy3) {
            jy3 jy3Var = (jy3) obj;
            return this.D.equals(jy3Var.D) && this.E == jy3Var.E;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.D;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.E;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.E.hashCode() + (this.D.hashCode() * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.D + ", value=" + this.E + ")";
    }
}
