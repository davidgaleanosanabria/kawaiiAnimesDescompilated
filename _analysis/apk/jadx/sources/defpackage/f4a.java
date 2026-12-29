package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class f4a implements j90 {
    public final String b;

    public final boolean equals(Object obj) {
        if (obj instanceof f4a) {
            return this.b.equals(((f4a) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return dl4.n("StringAnnotation(value=", this.b, ")");
    }
}
