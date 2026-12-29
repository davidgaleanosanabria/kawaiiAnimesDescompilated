package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class lz0 extends IllegalStateException implements yj2 {
    public final long D;
    public final long E;

    /* JADX WARN: Illegal instructions before constructor call */
    public lz0(long j, long j2) {
        StringBuilder sbR = ll7.r(j2, "Body.size is too small. Body: ", ", Content-Length: ");
        sbR.append(j);
        super(sbR.toString());
        this.D = j;
        this.E = j2;
    }

    @Override // defpackage.yj2
    public final Throwable a() {
        lz0 lz0Var = new lz0(this.D, this.E);
        lz0Var.initCause(this);
        return lz0Var;
    }
}
