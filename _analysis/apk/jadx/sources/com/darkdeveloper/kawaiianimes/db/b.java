package com.darkdeveloper.kawaiianimes.db;

import defpackage.i57;
import defpackage.nz9;
import defpackage.vd4;
import defpackage.zj8;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;

    public /* synthetic */ b(AnimeQueries animeQueries, zj8 zj8Var, byte b) {
        this.D = b;
        this.E = animeQueries;
        this.F = zj8Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        Object obj2 = this.E;
        Object obj3 = this.F;
        switch (b) {
            case 0:
                return AnimeQueries.SearchAdvancedQuery.execute$lambda$0((AnimeQueries.SearchAdvancedQuery) obj3, (AnimeQueries) obj2, (nz9) obj);
            case 1:
                return AnimeQueries.SelectByBroadcastQuery.execute$lambda$0((AnimeQueries) obj2, (AnimeQueries.SelectByBroadcastQuery) obj3, (nz9) obj);
            case 2:
                return AnimeQueries.SelectByIdQuery.execute$lambda$0((AnimeQueries) obj2, (AnimeQueries.SelectByIdQuery) obj3, (nz9) obj);
            case 3:
                return AnimeQueries.SelectByIdsQuery.execute$lambda$0((AnimeQueries.SelectByIdsQuery) obj3, (AnimeQueries) obj2, (nz9) obj);
            case 4:
                return AnimeQueries.SelectByStatusQuery.execute$lambda$0((AnimeQueries) obj2, (AnimeQueries.SelectByStatusQuery) obj3, (nz9) obj);
            case 5:
                return AnimeQueries.SelectLanguagesForAnimeQuery.execute$lambda$0((AnimeQueries) obj2, (AnimeQueries.SelectLanguagesForAnimeQuery) obj3, (nz9) obj);
            case 6:
                return AnimeQueries.SelectLanguagesForAnimesQuery.execute$lambda$0((AnimeQueries.SelectLanguagesForAnimesQuery) obj3, (AnimeQueries) obj2, (nz9) obj);
            case 7:
                return AnimeQueries.SelectRecommendationsQuery.execute$lambda$0((AnimeQueries) obj2, (AnimeQueries.SelectRecommendationsQuery) obj3, (nz9) obj);
            case 8:
                return AnimeQueries.SelectSearchCandidatesQuery.execute$lambda$0((AnimeQueries.SelectSearchCandidatesQuery) obj3, (AnimeQueries) obj2, (nz9) obj);
            case 9:
                return DownloadedEpisodeQueries.CountValidQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.CountValidQuery) obj2, (nz9) obj);
            case 10:
                return DownloadedEpisodeQueries.IsEpisodeDownloadedQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.IsEpisodeDownloadedQuery) obj2, (nz9) obj);
            case 11:
                return DownloadedEpisodeQueries.SelectActiveQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.SelectActiveQuery) obj2, (nz9) obj);
            case 12:
                return DownloadedEpisodeQueries.SelectAllQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.SelectAllQuery) obj2, (nz9) obj);
            case 13:
                return DownloadedEpisodeQueries.SelectByAnimeQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.SelectByAnimeQuery) obj2, (nz9) obj);
            case 14:
                return DownloadedEpisodeQueries.SelectByIdQuery.execute$lambda$0((DownloadedEpisodeQueries.SelectByIdQuery) obj3, (DownloadedEpisodeQueries) obj2, (nz9) obj);
            case 15:
                return DownloadedEpisodeQueries.SelectCompletedQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.SelectCompletedQuery) obj2, (nz9) obj);
            case 16:
                return DownloadedEpisodeQueries.SelectEpisodeQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.SelectEpisodeQuery) obj2, (nz9) obj);
            case 17:
                return DownloadedEpisodeQueries.SelectNextPausedQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.SelectNextPausedQuery) obj2, (nz9) obj);
            case 18:
                return DownloadedEpisodeQueries.SelectNextQueuedQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.SelectNextQueuedQuery) obj2, (nz9) obj);
            case 19:
                return DownloadedEpisodeQueries.SelectWatchedDownloadIdsQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.SelectWatchedDownloadIdsQuery) obj2, (nz9) obj);
            case 20:
                return DownloadedEpisodeQueries.TotalDownloadedBytesQuery.execute$lambda$0((DownloadedEpisodeQueries) obj3, (DownloadedEpisodeQueries.TotalDownloadedBytesQuery) obj2, (nz9) obj);
            case 21:
                return EpisodeQueries.CountByAnimeIdsQuery.execute$lambda$0((EpisodeQueries.CountByAnimeIdsQuery) obj3, (EpisodeQueries) obj2, (nz9) obj);
            case 22:
                return EpisodeQueries.CountByAnimeQuery.execute$lambda$0((EpisodeQueries) obj3, (EpisodeQueries.CountByAnimeQuery) obj2, (nz9) obj);
            case 23:
                return EpisodeQueries.SelectByAnimeAndNumberQuery.execute$lambda$0((EpisodeQueries) obj3, (EpisodeQueries.SelectByAnimeAndNumberQuery) obj2, (nz9) obj);
            case 24:
                return EpisodeQueries.SelectByAnimeAndNumberWithAnimeQuery.execute$lambda$0((EpisodeQueries) obj3, (EpisodeQueries.SelectByAnimeAndNumberWithAnimeQuery) obj2, (nz9) obj);
            case 25:
                return EpisodeQueries.SelectByAnimeIdQuery.execute$lambda$0((EpisodeQueries) obj3, (EpisodeQueries.SelectByAnimeIdQuery) obj2, (nz9) obj);
            case 26:
                return EpisodeQueries.SelectByIdQuery.execute$lambda$0((EpisodeQueries) obj3, (EpisodeQueries.SelectByIdQuery) obj2, (nz9) obj);
            case 27:
                return EpisodeQueries.SelectLanguagesForEpisodeQuery.execute$lambda$0((EpisodeQueries) obj3, (EpisodeQueries.SelectLanguagesForEpisodeQuery) obj2, (nz9) obj);
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                return EpisodeQueries.SelectNextQuery.execute$lambda$0((EpisodeQueries) obj3, (EpisodeQueries.SelectNextQuery) obj2, (nz9) obj);
            default:
                return EpisodeQueries.SelectPreviousQuery.execute$lambda$0((EpisodeQueries) obj3, (EpisodeQueries.SelectPreviousQuery) obj2, (nz9) obj);
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, byte b) {
        this.D = b;
        this.F = obj;
        this.E = obj2;
    }
}
