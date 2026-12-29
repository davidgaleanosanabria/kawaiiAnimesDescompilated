package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nn1 implements pn1 {
    public final kn1 a;

    public nn1(kn1 kn1Var) {
        this.a = kn1Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof nn1) && this.a == ((nn1) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(decision=" + this.a + ")";
    }
}
