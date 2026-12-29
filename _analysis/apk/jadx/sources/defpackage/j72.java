package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j72 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ u72 E;

    public /* synthetic */ j72(u72 u72Var, byte b) {
        this.D = b;
        this.E = u72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        u72 u72Var = this.E;
        switch (b) {
            case 0:
                u72.g(u72Var);
                break;
            default:
                u72Var.invalidateOptionsMenu();
                break;
        }
    }
}
