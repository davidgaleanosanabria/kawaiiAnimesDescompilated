package defpackage;

import com.darkdeveloper.kawaiianimes.db.UserDataQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cfb implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ me4 E;
    public final /* synthetic */ UserDataQueries F;

    public /* synthetic */ cfb(me4 me4Var, UserDataQueries userDataQueries, byte b) {
        this.D = b;
        this.E = me4Var;
        this.F = userDataQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        UserDataQueries userDataQueries = this.F;
        me4 me4Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return UserDataQueries.selectWatchingWithAnime$lambda$0(me4Var, userDataQueries, lz9Var);
            case 1:
                return UserDataQueries.selectViewsWithAnime$lambda$0(me4Var, userDataQueries, lz9Var);
            case 2:
                return UserDataQueries.selectWatchLaterWithAnime$lambda$0(me4Var, userDataQueries, lz9Var);
            default:
                return UserDataQueries.selectFavoritesWithAnime$lambda$0(me4Var, userDataQueries, lz9Var);
        }
    }
}
