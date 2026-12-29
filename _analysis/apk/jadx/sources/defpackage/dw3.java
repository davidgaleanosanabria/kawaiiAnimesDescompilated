package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dw3 {
    public final tv3 a;
    public final List b;
    public final List c;
    public final boolean d;

    public dw3(tv3 tv3Var, List list, List list2, boolean z) {
        this.a = tv3Var;
        this.b = list;
        this.c = list2;
        this.d = z;
    }

    public static dw3 a(dw3 dw3Var, tv3 tv3Var, List list, List list2, boolean z, int i) {
        if ((i & 1) != 0) {
            tv3Var = dw3Var.a;
        }
        if ((i & 2) != 0) {
            list = dw3Var.b;
        }
        if ((i & 4) != 0) {
            list2 = dw3Var.c;
        }
        dw3Var.getClass();
        list.getClass();
        list2.getClass();
        return new dw3(tv3Var, list, list2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw3)) {
            return false;
        }
        dw3 dw3Var = (dw3) obj;
        return this.a == dw3Var.a && this.b.equals(dw3Var.b) && this.c.equals(dw3Var.c) && this.d == dw3Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ll7.g(this.c, ll7.g(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "ExploreUiState(selectedCategory=" + this.a + ", animes=" + this.b + ", animesWithCount=" + this.c + ", isLoading=" + this.d + ")";
    }
}
