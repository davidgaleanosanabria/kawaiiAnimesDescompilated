package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s99 {
    public final i14 a;
    public final short b;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public s99(i14 i14Var, long j) {
        this.a = i14Var;
        this.b = (int) j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s99)) {
            return false;
        }
        s99 s99Var = (s99) obj;
        return this.a.equals(s99Var.a) && ((long) this.b) == ((long) s99Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchRequest(filters=" + this.a + ", debounceMillis=" + this.b + ")";
    }
}
