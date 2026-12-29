package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ha5 extends fa5 {
    public static final ha5 G = new ha5(1, 0, 1);

    @Override // defpackage.fa5
    public final boolean equals(Object obj) {
        if (!(obj instanceof ha5)) {
            return false;
        }
        if (isEmpty() && ((ha5) obj).isEmpty()) {
            return true;
        }
        ha5 ha5Var = (ha5) obj;
        return this.D == ha5Var.D && this.E == ha5Var.E;
    }

    @Override // defpackage.fa5
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.D * 31) + this.E;
    }

    @Override // defpackage.fa5
    public final boolean isEmpty() {
        return this.D > this.E;
    }

    @Override // defpackage.fa5
    public final String toString() {
        return this.D + ".." + this.E;
    }
}
