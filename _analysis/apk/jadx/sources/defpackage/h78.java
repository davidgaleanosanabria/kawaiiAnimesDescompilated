package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class h78 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final List d;
    public final int e;

    public h78(boolean z, boolean z2, boolean z3, List list, int i) {
        list.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = list;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h78)) {
            return false;
        }
        h78 h78Var = (h78) obj;
        return this.a == h78Var.a && this.b == h78Var.b && this.c == h78Var.c && vc5.c(this.d, h78Var.d) && this.e == h78Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ll7.g(this.d, rz1.e(rz1.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PremiumSessionStatus(eligible=");
        sb.append(this.a);
        sb.append(", activeHere=");
        sb.append(this.b);
        sb.append(", activeElsewhere=");
        sb.append(this.c);
        sb.append(", devices=");
        sb.append(this.d);
        sb.append(", limit=");
        return rz1.l(sb, this.e, ")");
    }
}
