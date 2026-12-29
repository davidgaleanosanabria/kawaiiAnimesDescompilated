package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nz0 extends IllegalStateException implements yj2 {
    public final String D;
    public final String E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz0(String str, String str2) {
        super("Header " + str + " is not allowed for " + str2);
        str.getClass();
        str2.getClass();
        this.D = str;
        this.E = str2;
    }

    @Override // defpackage.yj2
    public final Throwable a() {
        nz0 nz0Var = new nz0(this.D, this.E);
        nz0Var.initCause(this);
        return nz0Var;
    }
}
