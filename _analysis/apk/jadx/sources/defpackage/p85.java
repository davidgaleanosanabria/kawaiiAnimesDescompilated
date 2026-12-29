package defpackage;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class p85 {
    public static final p85 e = new p85(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public p85(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static p85 a(p85 p85Var, p85 p85Var2) {
        return c(Math.max(p85Var.a, p85Var2.a), Math.max(p85Var.b, p85Var2.b), Math.max(p85Var.c, p85Var2.c), Math.max(p85Var.d, p85Var2.d));
    }

    public static p85 b(p85 p85Var, p85 p85Var2) {
        return c(Math.min(p85Var.a, p85Var2.a), Math.min(p85Var.b, p85Var2.b), Math.min(p85Var.c, p85Var2.c), Math.min(p85Var.d, p85Var2.d));
    }

    public static p85 c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new p85(i, i2, i3, i4);
    }

    public static p85 d(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return we0.n(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p85.class != obj.getClass()) {
            return false;
        }
        p85 p85Var = (p85) obj;
        return this.d == p85Var.d && this.a == p85Var.a && this.c == p85Var.c && this.b == p85Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return dl4.q(sb, this.d, s1.END_OBJ);
    }
}
