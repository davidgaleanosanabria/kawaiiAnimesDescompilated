package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c15 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public c15(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final c15 a(long j, long j2, long j3, long j4, long j5, long j6) {
        return new c15(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d, j5 != 16 ? j5 : this.e, j6 != 16 ? j6 : this.f);
    }

    public final x0a containerColor$androidx_compose_material3_material3(boolean z, boolean z2, ae2 ae2Var, int i) {
        long j;
        if (z) {
            j = !z2 ? this.a : this.e;
        } else {
            j = this.c;
        }
        return vv9.rememberUpdatedState(new k02(j), ae2Var, 0);
    }

    public final x0a contentColor$androidx_compose_material3_material3(boolean z, boolean z2, ae2 ae2Var, int i) {
        long j;
        if (z) {
            j = !z2 ? this.b : this.f;
        } else {
            j = this.d;
        }
        return vv9.rememberUpdatedState(new k02(j), ae2Var, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c15)) {
            return false;
        }
        c15 c15Var = (c15) obj;
        return f9b.a(this.a, c15Var.a) && f9b.a(this.b, c15Var.b) && f9b.a(this.c, c15Var.c) && f9b.a(this.d, c15Var.d) && f9b.a(this.e, c15Var.e) && f9b.a(this.f, c15Var.f);
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + dl4.d(dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
    }
}
