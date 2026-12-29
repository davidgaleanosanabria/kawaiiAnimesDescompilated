package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o8 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ sd4 E;

    public /* synthetic */ o8(sd4 sd4Var, byte b) {
        this.D = b;
        this.E = sd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        sd4 sd4Var = this.E;
        switch (b) {
            case 0:
                sd4Var.invoke();
                break;
            case 1:
                sd4Var.invoke();
                break;
            case 2:
                sd4Var.invoke();
                break;
            case 3:
                sd4Var.invoke();
                break;
            default:
                sd4Var.invoke();
                break;
        }
    }
}
