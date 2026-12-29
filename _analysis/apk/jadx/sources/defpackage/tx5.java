package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tx5 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ p70 E;

    public /* synthetic */ tx5(p70 p70Var, byte b) {
        this.D = b;
        this.E = p70Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        p70 p70Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return wx5.MobileLanguageCard$lambda$0$0$1(p70Var, ae2Var, iIntValue);
            case 1:
                return wx5.DesktopLanguageCard$lambda$0$0$0$0(p70Var, ae2Var, iIntValue);
            default:
                return wx5.DesktopLanguageCard$lambda$0$0$0$1(p70Var, ae2Var, iIntValue);
        }
    }
}
