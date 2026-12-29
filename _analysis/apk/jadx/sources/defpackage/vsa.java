package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vsa {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public vsa(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final vsa a(long j, long j2, long j3, long j4, long j5, long j6) {
        return new vsa(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d, j5 != 16 ? j5 : this.e, j6 != 16 ? j6 : this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof vsa)) {
            return false;
        }
        vsa vsaVar = (vsa) obj;
        return f9b.a(this.a, vsaVar.a) && f9b.a(this.b, vsaVar.b) && f9b.a(this.c, vsaVar.c) && f9b.a(this.d, vsaVar.d) && f9b.a(this.e, vsaVar.e) && f9b.a(this.f, vsaVar.f);
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + dl4.d(dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
    }
}
