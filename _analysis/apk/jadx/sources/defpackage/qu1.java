package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qu1 {
    public final String a;
    public final String b;
    public final String c;

    public qu1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qu1)) {
            return false;
        }
        qu1 qu1Var = (qu1) obj;
        return this.a.equals(qu1Var.a) && this.b.equals(qu1Var.b) && this.c.equals(qu1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ll7.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return rz1.o(rz1.s("ChristmasSpecialDay(title=", this.a, ", subtitle=", this.b, ", badgeText="), this.c, ")");
    }
}
