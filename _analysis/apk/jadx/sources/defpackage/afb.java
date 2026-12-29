package defpackage;

import com.darkdeveloper.kawaiianimes.db.UserDataQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class afb implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ UserDataQueries E;

    public /* synthetic */ afb(UserDataQueries userDataQueries, byte b) {
        this.D = b;
        this.E = userDataQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        int iSelectViews$lambda$0;
        byte b = this.D;
        UserDataQueries userDataQueries = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                iSelectViews$lambda$0 = UserDataQueries.selectViews$lambda$0(userDataQueries, lz9Var);
                break;
            case 1:
                iSelectViews$lambda$0 = UserDataQueries.selectWatching$lambda$0(userDataQueries, lz9Var);
                break;
            case 2:
                iSelectViews$lambda$0 = UserDataQueries.selectWatchLater$lambda$0(userDataQueries, lz9Var);
                break;
            case 3:
                iSelectViews$lambda$0 = UserDataQueries.selectViewedEpisodeIds$lambda$0(userDataQueries, lz9Var);
                break;
            case 4:
                iSelectViews$lambda$0 = UserDataQueries.selectFollowedAnimeIds$lambda$1(userDataQueries, lz9Var);
                break;
            default:
                iSelectViews$lambda$0 = UserDataQueries.selectFavorites$lambda$0(userDataQueries, lz9Var);
                break;
        }
        return Integer.valueOf(iSelectViews$lambda$0);
    }
}
