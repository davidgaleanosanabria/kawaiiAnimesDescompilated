package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bj2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public bj2(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof bj2)) {
            return false;
        }
        bj2 bj2Var = (bj2) obj;
        return f9b.a(this.a, bj2Var.a) && f9b.a(this.b, bj2Var.b) && f9b.a(this.c, bj2Var.c) && f9b.a(this.d, bj2Var.d) && f9b.a(this.e, bj2Var.e);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        String strH = k02.h(this.a);
        String strH2 = k02.h(this.b);
        String strH3 = k02.h(this.c);
        String strH4 = k02.h(this.d);
        String strH5 = k02.h(this.e);
        StringBuilder sbS = rz1.s("ContextMenuColors(backgroundColor=", strH, ", textColor=", strH2, ", iconColor=");
        rz1.z(sbS, strH3, ", disabledTextColor=", strH4, ", disabledIconColor=");
        return rz1.o(sbS, strH5, ")");
    }
}
