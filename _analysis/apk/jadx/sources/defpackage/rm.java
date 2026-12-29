package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rm implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ x0a E;

    public /* synthetic */ rm(x0a x0aVar, byte b) {
        this.D = b;
        this.E = x0aVar;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        x0a x0aVar = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return vm.Dialog$lambda$2$0$0(x0aVar, ae2Var, iIntValue);
            case 1:
                return nh1.CalendarScreenContent$lambda$1$0$1$2(x0aVar, ae2Var, iIntValue);
            case 2:
                return wd3.SharedDownloadsScreen$lambda$7(x0aVar, ae2Var, iIntValue);
            case 3:
                return uq3.EpisodesScreenContent$lambda$2$1(x0aVar, ae2Var, iIntValue);
            case 4:
                return uq3.EpisodesScreenContent$lambda$1$0(x0aVar, ae2Var, iIntValue);
            case 5:
                return cw3.SharedExploreScreen$lambda$5$0(x0aVar, ae2Var, iIntValue);
            case 6:
                return kw6.ModalBottomSheetDialog_sW7UJKQ$lambda$3$0$0(x0aVar, ae2Var, iIntValue);
            case 7:
                return re7.NotificationInboxButton$lambda$4$0(x0aVar, ae2Var, iIntValue);
            case 8:
                return nw9.SocialMediaFab$lambda$4$6(x0aVar, ae2Var, iIntValue);
            case 9:
                return nw9.SocialMediaFab$lambda$4$7(x0aVar, ae2Var, iIntValue);
            default:
                return rsb.ModalWideNavigationRailDialog$lambda$2$0$0(x0aVar, ae2Var, iIntValue);
        }
    }
}
