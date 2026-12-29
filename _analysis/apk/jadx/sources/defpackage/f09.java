package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class f09 extends g09 {
    public final double h;
    public final cp7 i;
    public final int j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f09(double d, int i, int i2) {
        this(d, bp7.b, (i2 & 4) != 0 ? 0 : i);
        cp7.b.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f09)) {
            return false;
        }
        f09 f09Var = (f09) obj;
        return Double.compare(this.h, f09Var.h) == 0 && vc5.c(this.i, f09Var.i) && this.j == f09Var.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + ((this.i.hashCode() + (Double.hashCode(this.h) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(quality=");
        sb.append(this.h);
        sb.append(", parameters=");
        sb.append(this.i);
        sb.append(", segmentIncrement=");
        return dl4.q(sb, this.j, ')');
    }

    public f09(double d, cp7 cp7Var, int i) {
        cp7Var.getClass();
        this.h = d;
        this.i = cp7Var;
        this.j = i;
    }
}
