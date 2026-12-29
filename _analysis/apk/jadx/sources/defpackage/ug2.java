package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ug2 extends tg2 implements kb9 {
    public final long i;
    public final long j;

    public ug2(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // defpackage.kb9
    public final long a() {
        return this.j;
    }

    @Override // defpackage.kb9
    public final long b() {
        return this.b;
    }

    @Override // defpackage.kb9
    public final long d(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / ((long) this.e);
    }

    @Override // defpackage.tg2, defpackage.ta9
    public final sa9 f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                va9 va9Var = new va9(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / ((long) this.e))), Math.max(j5, j3 - j4));
                return new sa9(va9Var, va9Var);
            }
        }
        return super.f(j);
    }

    @Override // defpackage.kb9
    public final int g() {
        return this.e;
    }

    @Override // defpackage.tg2, defpackage.ta9
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
