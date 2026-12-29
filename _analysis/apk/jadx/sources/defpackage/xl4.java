package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xl4 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof xl4) {
            return this.a == ((xl4) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return ll7.j(this.a, "GridItemSpan(packedValue=", ")");
    }
}
