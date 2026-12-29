package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qt0 extends rx1 {
    public final nt0 a;

    public qt0(nt0 nt0Var) {
        this.a = nt0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rx1)) {
            return false;
        }
        rx1 rx1Var = (rx1) obj;
        Object obj2 = qx1.D;
        if (obj2.equals(obj2)) {
            return this.a.equals(((qt0) rx1Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((qx1.D.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + qx1.D + ", androidClientInfo=" + this.a + "}";
    }
}
