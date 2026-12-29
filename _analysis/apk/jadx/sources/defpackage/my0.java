package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class my0 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ny0 E;
    public final /* synthetic */ Object F;

    public /* synthetic */ my0(ny0 ny0Var, Object obj, byte b) {
        this.D = b;
        this.E = ny0Var;
        this.F = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        Object obj = this.F;
        ny0 ny0Var = this.E;
        switch (b) {
            case 0:
                int i = ny0Var.a - 1;
                ny0Var.a = i;
                if (i == 0) {
                    ny0Var.e(obj);
                }
                break;
            default:
                if (ny0Var.a == 0) {
                    ny0Var.e(obj);
                }
                break;
        }
    }
}
