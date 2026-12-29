package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o31 implements ta9 {
    public final q31 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public o31(q31 q31Var, long j, long j2, long j3, long j4, long j5) {
        this.a = q31Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // defpackage.ta9
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ta9
    public final sa9 f(long j) {
        va9 va9Var = new va9(j, p31.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new sa9(va9Var, va9Var);
    }

    @Override // defpackage.ta9
    public final long h() {
        return this.b;
    }
}
