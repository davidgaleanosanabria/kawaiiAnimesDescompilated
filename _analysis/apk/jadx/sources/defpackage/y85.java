package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y85 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public y85(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y85)) {
            return false;
        }
        y85 y85Var = (y85) obj;
        return this.a == y85Var.a && this.b == y85Var.b && this.c == y85Var.c && this.d == y85Var.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sbS = dl4.s("InsetsValues(left=", this.a, ", top=", this.b, ", right=");
        sbS.append(this.c);
        sbS.append(", bottom=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
