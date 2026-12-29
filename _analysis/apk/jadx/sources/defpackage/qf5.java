package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qf5 {
    public static final qf5 f = new qf5(null, false);
    public final ef7 a;
    public final l17 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public qf5(ef7 ef7Var, l17 l17Var, boolean z, boolean z2, boolean z3) {
        this.a = ef7Var;
        this.b = l17Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf5)) {
            return false;
        }
        qf5 qf5Var = (qf5) obj;
        return this.a == qf5Var.a && this.b == qf5Var.b && this.c == qf5Var.c && this.d == qf5Var.d && this.e == qf5Var.e;
    }

    public final int hashCode() {
        ef7 ef7Var = this.a;
        int iHashCode = (ef7Var == null ? 0 : ef7Var.hashCode()) * 31;
        l17 l17Var = this.b;
        return Boolean.hashCode(this.e) + rz1.e(rz1.e((iHashCode + (l17Var != null ? l17Var.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "JavaTypeQualifiers(nullability=" + this.a + ", mutability=" + this.b + ", definitelyNotNull=" + this.c + ", isNullabilityQualifierForWarning=" + this.d + ", isMutabilityQualifierForWarning=" + this.e + ')';
    }

    public /* synthetic */ qf5(ef7 ef7Var, boolean z) {
        this(ef7Var, null, z, false, false);
    }
}
