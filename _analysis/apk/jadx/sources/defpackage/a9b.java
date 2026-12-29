package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class a9b implements Comparable {
    public final int D;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return vc5.f(this.D ^ Integer.MIN_VALUE, ((a9b) obj).D ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a9b) {
            return this.D == ((a9b) obj).D;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.D);
    }

    public final String toString() {
        return String.valueOf(((long) this.D) & 4294967295L);
    }
}
