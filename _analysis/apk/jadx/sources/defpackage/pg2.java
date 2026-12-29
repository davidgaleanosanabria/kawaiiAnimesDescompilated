package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class pg2 {
    public static final pg2 b = new pg2("HTTP");
    public static final pg2 c = new pg2("HTTPS");
    public final String a;

    public pg2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof pg2) && this.a.equals(((pg2) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return hb6.l(new StringBuilder("ConnectorType(name="), this.a, ')');
    }
}
