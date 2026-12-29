package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class by4 {
    public static final by4 d = new by4("HTTP", 3, 0);
    public static final by4 e = new by4("HTTP", 2, 0);
    public static final by4 f = new by4("HTTP", 1, 1);
    public static final by4 g = new by4("HTTP", 1, 0);
    public static final by4 h = new by4("SPDY", 3, 0);
    public static final by4 i = new by4("QUIC", 1, 0);
    public final String a;
    public final int b;
    public final int c;

    public by4(String str, int i2, int i3) {
        this.a = str;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof by4)) {
            return false;
        }
        by4 by4Var = (by4) obj;
        return this.a.equals(by4Var.a) && this.b == by4Var.b && this.c == by4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + rz1.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.a + '/' + this.b + '.' + this.c;
    }
}
