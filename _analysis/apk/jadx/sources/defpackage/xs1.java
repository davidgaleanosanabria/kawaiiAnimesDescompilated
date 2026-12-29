package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xs1 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ long E;
    public final /* synthetic */ ge4 F;

    public /* synthetic */ xs1(long j, ge4 ge4Var, byte b) {
        this.D = b;
        this.E = j;
        this.F = ge4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        ge4 ge4Var = this.F;
        long j = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return ht1.leadingContent_XO_JAsU$lambda$0(j, ge4Var, ae2Var, iIntValue);
            case 1:
                return ht1.trailingContent_RPmYEkk$lambda$0(j, ge4Var, ae2Var, iIntValue);
            case 2:
                return a97.NavigationItem_8Df7sds$lambda$0(j, ge4Var, ae2Var, iIntValue);
            case 3:
                return a97.AnimatedNavigationItem_j37qMnw$lambda$0(j, ge4Var, ae2Var, iIntValue);
            case 4:
                return kha.CommonDecorationBox$lambda$8$0(j, ge4Var, ae2Var, iIntValue);
            default:
                return kha.CommonDecorationBox$lambda$9$0(j, ge4Var, ae2Var, iIntValue);
        }
    }
}
