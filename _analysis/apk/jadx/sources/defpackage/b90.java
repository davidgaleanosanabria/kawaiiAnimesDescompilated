package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b90 {
    public final int a;
    public final int b;
    public final long c;
    public final int d;

    public b90(int i, int i2, int i3, long j) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b90)) {
            return false;
        }
        b90 b90Var = (b90) obj;
        return this.a == b90Var.a && this.b == b90Var.b && this.c == b90Var.c && this.d == b90Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + dl4.d(rz1.d(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sbS = dl4.s("ScoredCandidate(id=", this.a, ", score=", this.b, ", views=");
        sbS.append(this.c);
        sbS.append(", nameLength=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
