package com.darkdeveloper.kawaiianimes.db;

import defpackage.nz9;
import defpackage.vd4;
import defpackage.zj8;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ zj8 E;

    public /* synthetic */ a(zj8 zj8Var, byte b) {
        this.D = b;
        this.E = zj8Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        zj8 zj8Var = this.E;
        switch (b) {
            case 0:
                return AnimeQueries.GetMaxIdAtUpdatedAtQuery.execute$lambda$0((AnimeQueries.GetMaxIdAtUpdatedAtQuery) zj8Var, (nz9) obj);
            case 1:
                return AnimeQueries.SearchByNameQuery.execute$lambda$0((AnimeQueries.SearchByNameQuery) zj8Var, (nz9) obj);
            case 2:
                return AnimeQueries.SelectByGenreQuery.execute$lambda$0((AnimeQueries.SelectByGenreQuery) zj8Var, (nz9) obj);
            case 3:
                return AnimeQueries.SelectByTypeQuery.execute$lambda$0((AnimeQueries.SelectByTypeQuery) zj8Var, (nz9) obj);
            case 4:
                return AnimeQueries.SelectMostViewedQuery.execute$lambda$0((AnimeQueries.SelectMostViewedQuery) zj8Var, (nz9) obj);
            case 5:
                return AnimeQueries.SelectMoviesQuery.execute$lambda$0((AnimeQueries.SelectMoviesQuery) zj8Var, (nz9) obj);
            case 6:
                return AnimeQueries.SelectNewQuery.execute$lambda$0((AnimeQueries.SelectNewQuery) zj8Var, (nz9) obj);
            case 7:
                return AnimeQueries.SelectPopularQuery.execute$lambda$0((AnimeQueries.SelectPopularQuery) zj8Var, (nz9) obj);
            case 8:
                return AnimeQueries.SelectPostersByExactNameQuery.execute$lambda$0((AnimeQueries.SelectPostersByExactNameQuery) zj8Var, (nz9) obj);
            case 9:
                return AnimeQueries.SelectRecentQuery.execute$lambda$0((AnimeQueries.SelectRecentQuery) zj8Var, (nz9) obj);
            case 10:
                return AnimeQueries.SelectWithLanguageQuery.execute$lambda$0((AnimeQueries.SelectWithLanguageQuery) zj8Var, (nz9) obj);
            case 11:
                return DownloadedEpisodeQueries.SelectByIdInternalQuery.execute$lambda$0((DownloadedEpisodeQueries.SelectByIdInternalQuery) zj8Var, (nz9) obj);
            case 12:
                return EpisodeQueries.GetMaxIdAtUpdatedAtQuery.execute$lambda$0((EpisodeQueries.GetMaxIdAtUpdatedAtQuery) zj8Var, (nz9) obj);
            case 13:
                return EpisodeQueries.SelectRecentQuery.execute$lambda$0((EpisodeQueries.SelectRecentQuery) zj8Var, (nz9) obj);
            case 14:
                return EpisodeQueries.SelectRecentWithAnimeQuery.execute$lambda$0((EpisodeQueries.SelectRecentWithAnimeQuery) zj8Var, (nz9) obj);
            case 15:
                return NotificationQueries.CountUnreadQuery.execute$lambda$0((NotificationQueries.CountUnreadQuery) zj8Var, (nz9) obj);
            case 16:
                return NotificationQueries.SelectVisibleQuery.execute$lambda$0((NotificationQueries.SelectVisibleQuery) zj8Var, (nz9) obj);
            case 17:
                return PlayerQueries.GetMaxIdAtUpdatedAtQuery.execute$lambda$0((PlayerQueries.GetMaxIdAtUpdatedAtQuery) zj8Var, (nz9) obj);
            case 18:
                return PointUnlockedEpisodeQueries.IsPointUnlockedQuery.execute$lambda$0((PointUnlockedEpisodeQueries.IsPointUnlockedQuery) zj8Var, (nz9) obj);
            default:
                return UserDataQueries.SelectSearchedAnimesQuery.execute$lambda$0((UserDataQueries.SelectSearchedAnimesQuery) zj8Var, (nz9) obj);
        }
    }
}
