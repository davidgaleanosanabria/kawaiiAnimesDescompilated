package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iy8 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public iy8(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy8)) {
            return false;
        }
        iy8 iy8Var = (iy8) obj;
        return f9b.a(this.a, iy8Var.a) && f9b.a(this.b, iy8Var.b) && f9b.a(this.c, iy8Var.c) && f9b.a(this.d, iy8Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }
}
