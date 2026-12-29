package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ia5 {
    public static final ia5 e = new ia5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public ia5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final long a() {
        return (((long) ((d() / 2) + this.a)) << 32) | (((long) ((b() / 2) + this.b)) & 4294967295L);
    }

    public final int b() {
        return this.d - this.b;
    }

    public final long c() {
        return (((long) this.a) << 32) | (((long) this.b) & 4294967295L);
    }

    public final int d() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia5)) {
            return false;
        }
        ia5 ia5Var = (ia5) obj;
        return this.a == ia5Var.a && this.b == ia5Var.b && this.c == ia5Var.c && this.d == ia5Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + rz1.d(this.c, rz1.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = dl4.s("IntRect.fromLTRB(", this.a, ", ", this.b, ", ");
        sbS.append(this.c);
        sbS.append(", ");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
