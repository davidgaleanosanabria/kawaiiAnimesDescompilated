package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wd6 {
    public final int a;
    public final int b;
    public final int c;

    public wd6(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wd6)) {
            return false;
        }
        wd6 wd6Var = (wd6) obj;
        return this.a == wd6Var.a && this.b == wd6Var.b && this.c == wd6Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + rz1.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return rz1.l(dl4.s("LocalCalendarDate(year=", this.a, ", month=", this.b, ", dayOfMonth="), this.c, ")");
    }
}
