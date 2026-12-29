package defpackage;

import com.darkdeveloper.kawaiianimes.db.UserDataQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yeb implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ UserDataQueries E;
    public final /* synthetic */ int F;
    public final /* synthetic */ int G;

    public /* synthetic */ yeb(UserDataQueries userDataQueries, int i, int i2, byte b) {
        this.D = b;
        this.E = userDataQueries;
        this.F = i;
        this.G = i2;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        int i = this.G;
        int i2 = this.F;
        UserDataQueries userDataQueries = this.E;
        nz9 nz9Var = (nz9) obj;
        switch (b) {
            case 0:
                return UserDataQueries.deleteProgressByEpisode$lambda$0(userDataQueries, i2, i, nz9Var);
            case 1:
                return UserDataQueries.deleteFavorite$lambda$0(userDataQueries, i2, i, nz9Var);
            case 2:
                return UserDataQueries.deleteWatchLater$lambda$0(userDataQueries, i2, i, nz9Var);
            case 3:
                return UserDataQueries.deleteProgressByAnime$lambda$0(userDataQueries, i2, i, nz9Var);
            case 4:
                return UserDataQueries.unmarkEpisodeViewed$lambda$0(userDataQueries, i2, i, nz9Var);
            case 5:
                return UserDataQueries.deleteView$lambda$0(userDataQueries, i2, i, nz9Var);
            default:
                return UserDataQueries.deleteWatching$lambda$0(userDataQueries, i2, i, nz9Var);
        }
    }
}
