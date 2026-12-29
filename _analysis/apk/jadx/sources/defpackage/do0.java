package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class do0 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ b85 E;
    public final /* synthetic */ dt2 F;

    public /* synthetic */ do0(b85 b85Var, dt2 dt2Var, byte b) {
        this.D = b;
        this.E = b85Var;
        this.F = dt2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.D) {
            case 0:
                b85 b85Var = this.E;
                dt2 dt2Var = this.F;
                jo0 jo0Var = (jo0) b85Var.F;
                String str = iib.a;
                jo0Var.B(dt2Var);
                break;
            default:
                b85 b85Var2 = this.E;
                dt2 dt2Var2 = this.F;
                synchronized (dt2Var2) {
                }
                jo0 jo0Var2 = (jo0) b85Var2.F;
                String str2 = iib.a;
                jo0Var2.k(dt2Var2);
                break;
        }
    }
}
