package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ox5 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ h37 E;
    public final /* synthetic */ h37 F;

    public /* synthetic */ ox5(h37 h37Var, h37 h37Var2, byte b) {
        this.D = b;
        this.E = h37Var;
        this.F = h37Var2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        h37 h37Var = this.F;
        h37 h37Var2 = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return wx5.MobileLanguageSelection$lambda$11(h37Var2, h37Var, ae2Var, iIntValue);
            default:
                return wx5.DesktopLanguageSelection$lambda$10(h37Var2, h37Var, ae2Var, iIntValue);
        }
    }
}
