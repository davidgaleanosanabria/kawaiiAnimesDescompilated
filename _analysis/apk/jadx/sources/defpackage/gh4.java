package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gh4 {
    public final byte a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public gh4(int i, long j, long j2, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh4)) {
            return false;
        }
        gh4 gh4Var = (gh4) obj;
        return this.a == gh4Var.a && this.b.equals(gh4Var.b) && this.c.equals(gh4Var.c) && f9b.a(this.d, gh4Var.d) && f9b.a(this.e, gh4Var.e);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + dl4.d(ll7.e(ll7.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), this.d, 31);
    }

    public final String toString() {
        String strH = k02.h(this.d);
        String strH2 = k02.h(this.e);
        StringBuilder sbQ = rz1.q(this.a, "Genre(id=", ", name=", this.b, ", slug=");
        rz1.z(sbQ, this.c, ", colorStart=", strH, ", colorEnd=");
        return rz1.o(sbQ, strH2, ")");
    }
}
