package defpackage;

import com.darkdeveloper.kawaiianimes.db.UserDataQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class efb implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ UserDataQueries E;
    public final /* synthetic */ int F;
    public final /* synthetic */ String G;

    public /* synthetic */ efb(UserDataQueries userDataQueries, int i, String str, byte b) {
        this.D = b;
        this.E = userDataQueries;
        this.F = i;
        this.G = str;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        String str = this.G;
        int i = this.F;
        UserDataQueries userDataQueries = this.E;
        nz9 nz9Var = (nz9) obj;
        switch (b) {
            case 0:
                return UserDataQueries.migrateViews$lambda$0(userDataQueries, i, str, nz9Var);
            case 1:
                return UserDataQueries.migrateWatching$lambda$0(userDataQueries, i, str, nz9Var);
            case 2:
                return UserDataQueries.migrateWatchLater$lambda$0(userDataQueries, i, str, nz9Var);
            case 3:
                return UserDataQueries.migrateFavorites$lambda$0(userDataQueries, i, str, nz9Var);
            default:
                return UserDataQueries.migrateViewedEpisodes$lambda$0(userDataQueries, i, str, nz9Var);
        }
    }
}
