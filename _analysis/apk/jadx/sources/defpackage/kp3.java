package defpackage;

import com.darkdeveloper.kawaiianimes.db.EpisodeQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kp3 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ le4 E;
    public final /* synthetic */ EpisodeQueries F;

    public /* synthetic */ kp3(le4 le4Var, EpisodeQueries episodeQueries, byte b) {
        this.D = b;
        this.E = le4Var;
        this.F = episodeQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        EpisodeQueries episodeQueries = this.F;
        le4 le4Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return EpisodeQueries.selectCalendarLatestEpisodes$lambda$0(le4Var, episodeQueries, lz9Var);
            case 1:
                return EpisodeQueries.selectByAnimeId$lambda$0(le4Var, episodeQueries, lz9Var);
            case 2:
                return EpisodeQueries.selectNext$lambda$0(le4Var, episodeQueries, lz9Var);
            case 3:
                return EpisodeQueries.selectPrevious$lambda$0(le4Var, episodeQueries, lz9Var);
            case 4:
                return EpisodeQueries.selectById$lambda$0(le4Var, episodeQueries, lz9Var);
            case 5:
                return EpisodeQueries.selectByAnimeAndNumber$lambda$0(le4Var, episodeQueries, lz9Var);
            default:
                return EpisodeQueries.selectRecent$lambda$0(le4Var, episodeQueries, lz9Var);
        }
    }
}
