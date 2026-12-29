package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class bb3 extends IllegalStateException {
    public final String D;

    public bb3(ew4 ew4Var) {
        ew4Var.getClass();
        this.D = "Response already received: " + ew4Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.D;
    }
}
