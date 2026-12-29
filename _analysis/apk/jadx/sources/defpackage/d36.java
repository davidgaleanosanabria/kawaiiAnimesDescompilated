package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class d36 {
    public final int a;
    public final int b;

    public d36(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (!(i >= 0)) {
            p75.a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        p75.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d36)) {
            return false;
        }
        d36 d36Var = (d36) obj;
        return this.a == d36Var.a && this.b == d36Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return dl4.m("Interval(start=", this.a, ", end=", this.b, ")");
    }
}
