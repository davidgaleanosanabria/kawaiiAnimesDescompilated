package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y3c {
    public final String a;

    public y3c(String str) {
        v4c v4cVar = v4c.b;
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y3c)) {
            return false;
        }
        v4c v4cVar = v4c.b;
        return this.a.equals(((y3c) obj).a);
    }

    public final int hashCode() {
        return v4c.b.hashCode() ^ this.a.hashCode();
    }
}
