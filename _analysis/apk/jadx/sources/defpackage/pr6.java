package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pr6 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public pr6(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final pr6 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new pr6(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(pr6 pr6Var) {
        if (pr6Var == null) {
            return false;
        }
        if (this == pr6Var) {
            return true;
        }
        return this.a.equals(pr6Var.a) && this.b == pr6Var.b && this.c == pr6Var.c && this.d == pr6Var.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr6)) {
            return false;
        }
        pr6 pr6Var = (pr6) obj;
        return b(pr6Var) && this.e == pr6Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public pr6(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public pr6(int i, long j, Object obj) {
        this(obj, -1, -1, j, i);
    }

    public pr6(Object obj) {
        this(obj, -1L);
    }
}
