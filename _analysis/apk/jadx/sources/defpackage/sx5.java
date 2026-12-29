package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sx5 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ay5 E;

    public /* synthetic */ sx5(ay5 ay5Var, byte b) {
        this.D = b;
        this.E = ay5Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        ay5 ay5Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return wx5.DesktopLanguageSelection$lambda$11(ay5Var, ae2Var, iIntValue);
            default:
                return wx5.MobileLanguageSelection$lambda$12$0(ay5Var, ae2Var, iIntValue);
        }
    }
}
