package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l46 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ m46 E;

    public /* synthetic */ l46(m46 m46Var, byte b) {
        this.D = b;
        this.E = m46Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        m46 m46Var = this.E;
        switch (b) {
            case 0:
                return Float.valueOf(m46Var.S.a());
            case 1:
                return Float.valueOf(m46Var.S.e());
            default:
                return Float.valueOf(m46Var.S.b() - m46Var.S.c());
        }
    }
}
