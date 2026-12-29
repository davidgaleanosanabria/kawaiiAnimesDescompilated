package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wsa implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ f89 E;

    public /* synthetic */ wsa(f89 f89Var, byte b) {
        this.D = b;
        this.E = f89Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        boolean z = true;
        f89 f89Var = this.E;
        switch (b) {
            case 0:
                k79 k79VarF = f89Var.f();
                if ((k79VarF != null ? k79VarF.a() : 0) != 0) {
                    z = false;
                }
                break;
            default:
                k79 k79VarF2 = f89Var.f();
                if ((k79VarF2 != null ? k79VarF2.a() : 0) != 0) {
                    z = false;
                }
                break;
        }
        return Boolean.valueOf(z);
    }
}
