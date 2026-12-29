package defpackage;

import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qc3 implements vd4 {
    public final /* synthetic */ byte D = 1;
    public final /* synthetic */ DownloadedEpisodeQueries E;
    public final /* synthetic */ int F;
    public final /* synthetic */ String G;

    public /* synthetic */ qc3(DownloadedEpisodeQueries downloadedEpisodeQueries, int i, String str) {
        this.E = downloadedEpisodeQueries;
        this.F = i;
        this.G = str;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        String str = this.G;
        int i = this.F;
        DownloadedEpisodeQueries downloadedEpisodeQueries = this.E;
        nz9 nz9Var = (nz9) obj;
        switch (b) {
            case 0:
                return DownloadedEpisodeQueries.L(downloadedEpisodeQueries, i, str, nz9Var);
            default:
                return DownloadedEpisodeQueries.updateStatus$lambda$0(downloadedEpisodeQueries, i, str, nz9Var);
        }
    }

    public /* synthetic */ qc3(String str, DownloadedEpisodeQueries downloadedEpisodeQueries, int i) {
        this.G = str;
        this.E = downloadedEpisodeQueries;
        this.F = i;
    }
}
