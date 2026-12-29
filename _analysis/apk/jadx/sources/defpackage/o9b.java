package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class o9b implements Comparable {
    public final short D;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return vc5.f(this.D & 65535, ((o9b) obj).D & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o9b) {
            return this.D == ((o9b) obj).D;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.D);
    }

    public final String toString() {
        return String.valueOf(this.D & 65535);
    }
}
