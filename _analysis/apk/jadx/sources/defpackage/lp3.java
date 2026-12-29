package defpackage;

import com.darkdeveloper.kawaiianimes.db.EpisodeQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lp3 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ oe4 E;
    public final /* synthetic */ EpisodeQueries F;

    public /* synthetic */ lp3(oe4 oe4Var, EpisodeQueries episodeQueries, byte b) {
        this.D = b;
        this.E = oe4Var;
        this.F = episodeQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        EpisodeQueries episodeQueries = this.F;
        oe4 oe4Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return EpisodeQueries.selectByAnimeAndNumberWithAnime$lambda$0(oe4Var, episodeQueries, lz9Var);
            default:
                return EpisodeQueries.selectRecentWithAnime$lambda$0(oe4Var, episodeQueries, lz9Var);
        }
    }
}
