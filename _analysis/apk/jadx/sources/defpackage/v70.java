package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v70 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ h37 E;

    public /* synthetic */ v70(h37 h37Var, byte b) {
        this.D = b;
        this.E = h37Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        h37 h37Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return w70.AnimeOverview$lambda$4$1(h37Var, ae2Var, iIntValue);
            case 1:
                return rp5.SharedKawaiiPointsScreen$lambda$9(h37Var, ae2Var, iIntValue);
            case 2:
                return up5.KawaiiToast$lambda$7$2$0(h37Var, ae2Var, iIntValue);
            case 3:
                return ah6.SharedLoginScreen$lambda$22$0$0$4(h37Var, ae2Var, iIntValue);
            case 4:
                return ah6.SharedLoginScreen$lambda$22$0$0$4$1(h37Var, ae2Var, iIntValue);
            case 5:
                return re7.NotificationInboxScreen$lambda$14$4(h37Var, ae2Var, iIntValue);
            case 6:
                return re7.NotificationInboxScreen$lambda$17(h37Var, ae2Var, iIntValue);
            case 7:
                return n08.PlayerScreen$lambda$71$46(h37Var, ae2Var, iIntValue);
            case 8:
                return g78.PremiumSessionCard$lambda$11(h37Var, ae2Var, iIntValue);
            case 9:
                return lc8.SharedProfileScreen$lambda$17(h37Var, ae2Var, iIntValue);
            case 10:
                return lc8.ProfileContent$lambda$10(h37Var, ae2Var, iIntValue);
            case 11:
                return er8.SharedRegisterScreen$lambda$18$0$0$5$1(h37Var, ae2Var, iIntValue);
            case 12:
                return er8.SharedRegisterScreen$lambda$18$0$0$5(h37Var, ae2Var, iIntValue);
            default:
                return xnb.VipDiscordNotice$lambda$7(h37Var, ae2Var, iIntValue);
        }
    }
}
