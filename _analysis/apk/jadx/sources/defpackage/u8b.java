package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class u8b implements Comparable {
    public final byte D;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return vc5.f(this.D & 255, ((u8b) obj).D & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u8b) {
            return this.D == ((u8b) obj).D;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.D);
    }

    public final String toString() {
        return String.valueOf(this.D & 255);
    }
}
