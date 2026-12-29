package com.darkdeveloper.kawaiianimes.db;

import defpackage.nz9;
import defpackage.vd4;
import defpackage.zj8;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ UserDataQueries E;
    public final /* synthetic */ zj8 F;

    public /* synthetic */ d(UserDataQueries userDataQueries, zj8 zj8Var, byte b) {
        this.D = b;
        this.E = userDataQueries;
        this.F = zj8Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        zj8 zj8Var = this.F;
        UserDataQueries userDataQueries = this.E;
        switch (b) {
            case 0:
                return UserDataQueries.SelectViewsForSyncQuery.execute$lambda$0(userDataQueries, (UserDataQueries.SelectViewsForSyncQuery) zj8Var, (nz9) obj);
            case 1:
                return UserDataQueries.SelectViewsQuery.execute$lambda$0(userDataQueries, (UserDataQueries.SelectViewsQuery) zj8Var, (nz9) obj);
            case 2:
                return UserDataQueries.SelectViewsWithAnimeQuery.execute$lambda$0(userDataQueries, (UserDataQueries.SelectViewsWithAnimeQuery) zj8Var, (nz9) obj);
            case 3:
                return UserDataQueries.SelectWatchLaterForSyncQuery.execute$lambda$0(userDataQueries, (UserDataQueries.SelectWatchLaterForSyncQuery) zj8Var, (nz9) obj);
            case 4:
                return UserDataQueries.SelectWatchLaterQuery.execute$lambda$0(userDataQueries, (UserDataQueries.SelectWatchLaterQuery) zj8Var, (nz9) obj);
            case 5:
                return UserDataQueries.SelectWatchLaterWithAnimeQuery.execute$lambda$0(userDataQueries, (UserDataQueries.SelectWatchLaterWithAnimeQuery) zj8Var, (nz9) obj);
            case 6:
                return UserDataQueries.SelectWatchingForSyncQuery.execute$lambda$0(userDataQueries, (UserDataQueries.SelectWatchingForSyncQuery) zj8Var, (nz9) obj);
            case 7:
                return UserDataQueries.SelectWatchingQuery.execute$lambda$0(userDataQueries, (UserDataQueries.SelectWatchingQuery) zj8Var, (nz9) obj);
            case 8:
                return UserDataQueries.SelectWatchingWithAnimeQuery.execute$lambda$0(userDataQueries, (UserDataQueries.SelectWatchingWithAnimeQuery) zj8Var, (nz9) obj);
            default:
                return UserDataQueries.ShouldAutoCompleteAnimeQuery.execute$lambda$0(userDataQueries, (UserDataQueries.ShouldAutoCompleteAnimeQuery) zj8Var, (nz9) obj);
        }
    }
}
