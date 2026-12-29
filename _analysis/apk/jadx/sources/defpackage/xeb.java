package defpackage;

import com.darkdeveloper.kawaiianimes.db.UserDataQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xeb implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ge4 E;
    public final /* synthetic */ UserDataQueries F;

    public /* synthetic */ xeb(ge4 ge4Var, UserDataQueries userDataQueries, byte b) {
        this.D = b;
        this.E = ge4Var;
        this.F = userDataQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        UserDataQueries userDataQueries = this.F;
        ge4 ge4Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return UserDataQueries.selectWatchLaterForSync$lambda$0(ge4Var, userDataQueries, lz9Var);
            case 1:
                return UserDataQueries.selectViewsForSync$lambda$0(ge4Var, userDataQueries, lz9Var);
            case 2:
                return UserDataQueries.selectFavoritesForSync$lambda$0(ge4Var, userDataQueries, lz9Var);
            default:
                return UserDataQueries.selectWatchingForSync$lambda$0(ge4Var, userDataQueries, lz9Var);
        }
    }
}
