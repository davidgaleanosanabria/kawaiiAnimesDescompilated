package defpackage;

import com.darkdeveloper.kawaiianimes.db.UserDataQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class veb implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ UserDataQueries E;
    public final /* synthetic */ int F;

    public /* synthetic */ veb(UserDataQueries userDataQueries, int i, byte b) {
        this.D = b;
        this.E = userDataQueries;
        this.F = i;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        int i = this.F;
        UserDataQueries userDataQueries = this.E;
        nz9 nz9Var = (nz9) obj;
        switch (b) {
            case 0:
                return UserDataQueries.deleteAllFavoritesForUser$lambda$0(userDataQueries, i, nz9Var);
            case 1:
                return UserDataQueries.deleteAllProgressForUser$lambda$0(userDataQueries, i, nz9Var);
            case 2:
                return UserDataQueries.migrateProgress$lambda$0(userDataQueries, i, nz9Var);
            case 3:
                return UserDataQueries.deleteAllWatchingForUser$lambda$0(userDataQueries, i, nz9Var);
            case 4:
                return UserDataQueries.deleteAllViewsForUser$lambda$0(userDataQueries, i, nz9Var);
            case 5:
                return UserDataQueries.deleteAllWatchLaterForUser$lambda$0(userDataQueries, i, nz9Var);
            case 6:
                return UserDataQueries.deleteSearchedAnime$lambda$0(userDataQueries, i, nz9Var);
            default:
                return UserDataQueries.deleteGuestConflictsProgress$lambda$0(userDataQueries, i, nz9Var);
        }
    }
}
