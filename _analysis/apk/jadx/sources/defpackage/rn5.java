package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class rn5 {
    public static final rn5 c = new rn5(null, null);
    public final vn5 a;
    public final ln5 b;

    public rn5(ln5 ln5Var, vn5 vn5Var) {
        String str;
        this.a = vn5Var;
        this.b = ln5Var;
        if ((vn5Var == null) == (ln5Var == null)) {
            return;
        }
        if (vn5Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + vn5Var + " requires type to be specified.";
        }
        nb9.g(str);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rn5)) {
            return false;
        }
        rn5 rn5Var = (rn5) obj;
        return this.a == rn5Var.a && vc5.c(this.b, rn5Var.b);
    }

    public final int hashCode() {
        vn5 vn5Var = this.a;
        int iHashCode = (vn5Var == null ? 0 : vn5Var.hashCode()) * 31;
        ln5 ln5Var = this.b;
        return iHashCode + (ln5Var != null ? ln5Var.hashCode() : 0);
    }

    public final String toString() {
        vn5 vn5Var = this.a;
        int i = vn5Var == null ? -1 : qn5.a[vn5Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        ln5 ln5Var = this.b;
        if (i == 1) {
            return String.valueOf(ln5Var);
        }
        if (i == 2) {
            return "in " + ln5Var;
        }
        if (i != 3) {
            z02.a();
            return null;
        }
        return "out " + ln5Var;
    }
}
