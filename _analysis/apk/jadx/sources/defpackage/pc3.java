package defpackage;

import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pc3 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ce4 E;
    public final /* synthetic */ DownloadedEpisodeQueries F;

    public /* synthetic */ pc3(ce4 ce4Var, DownloadedEpisodeQueries downloadedEpisodeQueries, byte b) {
        this.D = b;
        this.E = ce4Var;
        this.F = downloadedEpisodeQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this.F;
        ce4 ce4Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return DownloadedEpisodeQueries.selectCompleted$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
            case 1:
                return DownloadedEpisodeQueries.selectByIdInternal$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
            case 2:
                return DownloadedEpisodeQueries.selectNextPaused$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
            case 3:
                return DownloadedEpisodeQueries.selectEpisode$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
            case 4:
                return DownloadedEpisodeQueries.selectByAnime$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
            case 5:
                return DownloadedEpisodeQueries.selectById$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
            case 6:
                return DownloadedEpisodeQueries.selectActiveInternal$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
            case 7:
                return DownloadedEpisodeQueries.selectActive$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
            case 8:
                return DownloadedEpisodeQueries.selectAll$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
            default:
                return DownloadedEpisodeQueries.selectNextQueued$lambda$0(ce4Var, downloadedEpisodeQueries, lz9Var);
        }
    }
}
