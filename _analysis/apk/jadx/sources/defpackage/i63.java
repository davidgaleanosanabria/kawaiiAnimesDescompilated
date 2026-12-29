package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i63 {
    public final boolean a;
    public final boolean b;
    public final pa9 c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final byte g;
    public final float h;
    public final float i;
    public final float j;

    public i63(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = pa9.D;
        this.d = z3;
        this.e = true;
        this.f = "";
        this.g = (byte) 2;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i63)) {
            return false;
        }
        i63 i63Var = (i63) obj;
        if (this.a != i63Var.a || this.b != i63Var.b || this.c != i63Var.c || this.d != i63Var.d || this.e != i63Var.e || this.g != i63Var.g || !ke3.b(this.h, i63Var.h) || !ke3.b(this.i, i63Var.i)) {
            return false;
        }
        float f = i63Var.j;
        float f2 = this.j;
        return (Float.isNaN(f2) && Float.isNaN(f)) || f2 == f;
    }

    public final int hashCode() {
        return rz1.c(this.j, rz1.c(this.i, rz1.c(this.h, (rz1.e(rz1.e((this.c.hashCode() + rz1.e(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e) + this.g) * 961, 31), 31), 31);
    }

    public /* synthetic */ i63(int i) {
        this(true, true, (i & 4) != 0);
    }
}
