package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kp5 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ nu9 E;

    public /* synthetic */ kp5(nu9 nu9Var, byte b) {
        this.D = b;
        this.E = nu9Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        nu9 nu9Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return rp5.SharedKawaiiPointsScreen$lambda$6$1(nu9Var, ae2Var, iIntValue);
            case 1:
                return wx5.MobileLanguageSelection$lambda$13(nu9Var, ae2Var, iIntValue);
            default:
                return wq7.SharedPasswordRecoveryScreen$lambda$12(nu9Var, ae2Var, iIntValue);
        }
    }
}
