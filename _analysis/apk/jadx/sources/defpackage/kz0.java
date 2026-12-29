package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kz0 extends IllegalStateException implements yj2 {
    public final long D;

    public kz0(long j) {
        super(dl4.i(j, "Body.size is too long. Expected "));
        this.D = j;
    }

    @Override // defpackage.yj2
    public final Throwable a() {
        kz0 kz0Var = new kz0(this.D);
        kz0Var.initCause(this);
        return kz0Var;
    }
}
