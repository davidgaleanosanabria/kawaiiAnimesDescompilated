package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iy6 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof iy6) {
            return this.a == ((iy6) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return ll7.j(this.a, "IndirectPointerEventData(packedValue=", ")");
    }
}
