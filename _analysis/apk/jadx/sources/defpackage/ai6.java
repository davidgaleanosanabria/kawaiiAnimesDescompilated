package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ai6 extends yh6 {
    public static final ai6 G = new ai6(1, 0);

    public ai6(long j, long j2) {
        super(j, j2, 1L);
    }

    @Override // defpackage.yh6
    public final boolean equals(Object obj) {
        if (!(obj instanceof ai6)) {
            return false;
        }
        if (isEmpty() && ((ai6) obj).isEmpty()) {
            return true;
        }
        ai6 ai6Var = (ai6) obj;
        return this.D == ai6Var.D && this.E == ai6Var.E;
    }

    @Override // defpackage.yh6
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.E) + (Long.hashCode(this.D) * 31);
    }

    @Override // defpackage.yh6
    public final boolean isEmpty() {
        return this.D > this.E;
    }

    @Override // defpackage.yh6
    public final String toString() {
        return this.D + ".." + this.E;
    }
}
