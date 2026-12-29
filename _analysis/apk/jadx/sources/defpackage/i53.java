package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i53 {
    public final y17 a;
    public final y17 b;

    public i53(y17 y17Var, y17 y17Var2) {
        this.a = y17Var;
        this.b = y17Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i53)) {
            return false;
        }
        i53 i53Var = (i53) obj;
        return this.a.equals(i53Var.a) && this.b.equals(i53Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Devices(keyboards=" + this.a + ", mice=" + this.b + ")";
    }
}
