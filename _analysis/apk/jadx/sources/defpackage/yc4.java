package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yc4 extends RuntimeException {
    public final zc4 D;
    public final Throwable E;

    public yc4(zc4 zc4Var, Throwable th) {
        super(th);
        this.D = zc4Var;
        this.E = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.E;
    }
}
