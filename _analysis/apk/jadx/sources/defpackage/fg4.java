package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class fg4 {
    public final String a;

    public final boolean equals(Object obj) {
        if (obj instanceof fg4) {
            return this.a.equals(((fg4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ll7.o("GatewayUrl(url=", this.a, ')');
    }
}
