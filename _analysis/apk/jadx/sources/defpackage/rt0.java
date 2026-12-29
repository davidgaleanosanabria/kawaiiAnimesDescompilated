package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rt0 extends e72 {
    public final mv0 a;

    public rt0(mv0 mv0Var) {
        d72 d72Var = d72.D;
        this.a = mv0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e72)) {
            return false;
        }
        if (!this.a.equals(((rt0) ((e72) obj)).a)) {
            return false;
        }
        Object obj2 = d72.D;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ d72.D.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + d72.D + "}";
    }
}
