package com.darkdeveloper.kawaiianimes.db;

import defpackage.i57;
import defpackage.mua;
import defpackage.nz9;
import defpackage.vd4;
import defpackage.zj8;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ mua E;
    public final /* synthetic */ zj8 F;

    public /* synthetic */ c(mua muaVar, zj8 zj8Var, byte b) {
        this.D = b;
        this.E = muaVar;
        this.F = zj8Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        zj8 zj8Var = this.F;
        mua muaVar = this.E;
        switch (b) {
            case 0:
                return PlayerQueries.SelectAvailableLanguagesByAnimeNumberQuery.execute$lambda$0((PlayerQueries) muaVar, (PlayerQueries.SelectAvailableLanguagesByAnimeNumberQuery) zj8Var, (nz9) obj);
            case 1:
                return PlayerQueries.SelectAvailableLanguagesQuery.execute$lambda$0((PlayerQueries) muaVar, (PlayerQueries.SelectAvailableLanguagesQuery) zj8Var, (nz9) obj);
            case 2:
                return PlayerQueries.SelectByEpisodeAndLanguageQuery.execute$lambda$0((PlayerQueries) muaVar, (PlayerQueries.SelectByEpisodeAndLanguageQuery) zj8Var, (nz9) obj);
            case 3:
                return PlayerQueries.SelectByEpisodeIdQuery.execute$lambda$0((PlayerQueries) muaVar, (PlayerQueries.SelectByEpisodeIdQuery) zj8Var, (nz9) obj);
            case 4:
                return PlayerQueries.SelectByIdQuery.execute$lambda$0((PlayerQueries) muaVar, (PlayerQueries.SelectByIdQuery) zj8Var, (nz9) obj);
            case 5:
                return PlayerQueries.SelectEpisodeLanguagesByAnimeQuery.execute$lambda$0((PlayerQueries) muaVar, (PlayerQueries.SelectEpisodeLanguagesByAnimeQuery) zj8Var, (nz9) obj);
            case 6:
                return PlayerQueries.SelectServersForPlayerQuery.execute$lambda$0((PlayerQueries) muaVar, (PlayerQueries.SelectServersForPlayerQuery) zj8Var, (nz9) obj);
            case 7:
                return PlayerQueries.SelectWithServerQuery.execute$lambda$0((PlayerQueries) muaVar, (PlayerQueries.SelectWithServerQuery) zj8Var, (nz9) obj);
            case 8:
                return ServerQueries.SelectByIdQuery.execute$lambda$0((ServerQueries) muaVar, (ServerQueries.SelectByIdQuery) zj8Var, (nz9) obj);
            case 9:
                return UserDataQueries.GetAllProgressQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.GetAllProgressQuery) zj8Var, (nz9) obj);
            case 10:
                return UserDataQueries.GetLatestProgressForSyncQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.GetLatestProgressForSyncQuery) zj8Var, (nz9) obj);
            case 11:
                return UserDataQueries.HasAnyLocalListsQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.HasAnyLocalListsQuery) zj8Var, (nz9) obj);
            case 12:
                return UserDataQueries.IsEpisodeViewedQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.IsEpisodeViewedQuery) zj8Var, (nz9) obj);
            case 13:
                return UserDataQueries.IsFavoriteQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.IsFavoriteQuery) zj8Var, (nz9) obj);
            case 14:
                return UserDataQueries.IsViewQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.IsViewQuery) zj8Var, (nz9) obj);
            case 15:
                return UserDataQueries.IsWatchLaterQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.IsWatchLaterQuery) zj8Var, (nz9) obj);
            case 16:
                return UserDataQueries.IsWatchingQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.IsWatchingQuery) zj8Var, (nz9) obj);
            case 17:
                return UserDataQueries.MaxFavoriteUpdatedAtQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.MaxFavoriteUpdatedAtQuery) zj8Var, (nz9) obj);
            case 18:
                return UserDataQueries.MaxProgressUpdatedAtQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.MaxProgressUpdatedAtQuery) zj8Var, (nz9) obj);
            case 19:
                return UserDataQueries.MaxViewUpdatedAtQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.MaxViewUpdatedAtQuery) zj8Var, (nz9) obj);
            case 20:
                return UserDataQueries.MaxWatchLaterUpdatedAtQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.MaxWatchLaterUpdatedAtQuery) zj8Var, (nz9) obj);
            case 21:
                return UserDataQueries.MaxWatchingUpdatedAtQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.MaxWatchingUpdatedAtQuery) zj8Var, (nz9) obj);
            case 22:
                return UserDataQueries.SelectFavoritesForSyncQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.SelectFavoritesForSyncQuery) zj8Var, (nz9) obj);
            case 23:
                return UserDataQueries.SelectFavoritesQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.SelectFavoritesQuery) zj8Var, (nz9) obj);
            case 24:
                return UserDataQueries.SelectFavoritesWithAnimeQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.SelectFavoritesWithAnimeQuery) zj8Var, (nz9) obj);
            case 25:
                return UserDataQueries.SelectFollowedAnimeIdsQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.SelectFollowedAnimeIdsQuery) zj8Var, (nz9) obj);
            case 26:
                return UserDataQueries.SelectKeepWatchingWithAnimeQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.SelectKeepWatchingWithAnimeQuery) zj8Var, (nz9) obj);
            case 27:
                return UserDataQueries.SelectProgressByAnimeQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.SelectProgressByAnimeQuery) zj8Var, (nz9) obj);
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                return UserDataQueries.SelectProgressByEpisodeQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.SelectProgressByEpisodeQuery) zj8Var, (nz9) obj);
            default:
                return UserDataQueries.SelectViewedEpisodeIdsQuery.execute$lambda$0((UserDataQueries) muaVar, (UserDataQueries.SelectViewedEpisodeIdsQuery) zj8Var, (nz9) obj);
        }
    }
}
