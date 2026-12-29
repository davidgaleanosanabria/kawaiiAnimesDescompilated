package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qcb extends gq7 {
    public final g45 F;

    public qcb(String str, tr8 tr8Var) {
        super(str, null, false, 1);
        this.F = g45.x(tr8Var);
    }

    @Override // defpackage.gq7, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        g45 g45Var = this.F;
        if (g45Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + g45Var;
    }
}
