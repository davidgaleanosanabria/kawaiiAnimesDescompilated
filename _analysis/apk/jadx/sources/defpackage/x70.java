package defpackage;

import com.darkdeveloper.kawaiianimes.db.AnimeQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x70 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ce4 E;
    public final /* synthetic */ AnimeQueries F;

    public /* synthetic */ x70(ce4 ce4Var, AnimeQueries animeQueries, byte b) {
        this.D = b;
        this.E = ce4Var;
        this.F = animeQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        AnimeQueries animeQueries = this.F;
        ce4 ce4Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return AnimeQueries.selectByIds$lambda$0(ce4Var, animeQueries, lz9Var);
            case 1:
                return AnimeQueries.selectRecommendations$lambda$0(ce4Var, animeQueries, lz9Var);
            case 2:
                return AnimeQueries.selectByStatus$lambda$0(ce4Var, animeQueries, lz9Var);
            case 3:
                return AnimeQueries.selectMostViewed$lambda$0(ce4Var, animeQueries, lz9Var);
            case 4:
                return AnimeQueries.selectRecent$lambda$0(ce4Var, animeQueries, lz9Var);
            case 5:
                return AnimeQueries.selectById$lambda$0(ce4Var, animeQueries, lz9Var);
            case 6:
                return AnimeQueries.selectByBroadcast$lambda$0(ce4Var, animeQueries, lz9Var);
            case 7:
                return AnimeQueries.searchByName$lambda$0(ce4Var, animeQueries, lz9Var);
            case 8:
                return AnimeQueries.selectPopular$lambda$0(ce4Var, animeQueries, lz9Var);
            case 9:
                return AnimeQueries.selectMovies$lambda$0(ce4Var, animeQueries, lz9Var);
            case 10:
                return AnimeQueries.selectNew$lambda$0(ce4Var, animeQueries, lz9Var);
            case 11:
                return AnimeQueries.selectByGenre$lambda$0(ce4Var, animeQueries, lz9Var);
            case 12:
                return AnimeQueries.selectAll$lambda$0(ce4Var, animeQueries, lz9Var);
            case 13:
                return AnimeQueries.selectCalendarWeek$lambda$0(ce4Var, animeQueries, lz9Var);
            case 14:
                return AnimeQueries.selectByType$lambda$0(ce4Var, animeQueries, lz9Var);
            default:
                return AnimeQueries.searchAdvanced$lambda$0(ce4Var, animeQueries, lz9Var);
        }
    }
}
