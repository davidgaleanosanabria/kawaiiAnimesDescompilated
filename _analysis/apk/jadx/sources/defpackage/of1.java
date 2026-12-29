package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class of1 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ sd4 E;

    public /* synthetic */ of1(sd4 sd4Var, byte b) {
        this.D = b;
        this.E = sd4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        sd4 sd4Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return qf1.CacheClearDialog$lambda$0(sd4Var, ae2Var, iIntValue);
            case 1:
                return qf1.CacheClearDialog$lambda$1(sd4Var, ae2Var, iIntValue);
            case 2:
                return nh1.CalendarScreenContent$lambda$1$0$0(sd4Var, ae2Var, iIntValue);
            case 3:
                return uq3.DownloadMessageDialog$lambda$0(sd4Var, ae2Var, iIntValue);
            case 4:
                return uq3.EpisodesScreenContent$lambda$1$1(sd4Var, ae2Var, iIntValue);
            case 5:
                return cw3.SharedExploreScreen$lambda$5$1(sd4Var, ae2Var, iIntValue);
            case 6:
                return oh4.SharedGenreResultsScreen$lambda$1$0$1(sd4Var, ae2Var, iIntValue);
            case 7:
                return rp5.SharedKawaiiPointsScreen$lambda$6$0$0(sd4Var, ae2Var, iIntValue);
            case 8:
                return wx5.MobileLanguageSelection$lambda$12$1(sd4Var, ae2Var, iIntValue);
            case 9:
                return re7.NotificationInboxScreen$lambda$11$0(sd4Var, ae2Var, iIntValue);
            case 10:
                return cb8.SharedProfileListScreen$lambda$1$0$1(sd4Var, ae2Var, iIntValue);
            case 11:
                return ei9.SessionExpiredDialog$lambda$1(sd4Var, ae2Var, iIntValue);
            default:
                return nk9.SharedSettingsScreen$lambda$11$0(sd4Var, ae2Var, iIntValue);
        }
    }
}
