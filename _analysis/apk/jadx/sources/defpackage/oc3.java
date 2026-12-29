package defpackage;

import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oc3 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ String F;

    public /* synthetic */ oc3(String str, String str2, byte b) {
        this.D = b;
        this.E = str;
        this.F = str2;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        String str = this.F;
        String str2 = this.E;
        nz9 nz9Var = (nz9) obj;
        switch (b) {
            case 0:
                return DownloadedEpisodeQueries.markFailed$lambda$0(str2, str, nz9Var);
            default:
                return DownloadedEpisodeQueries.updateStreamUrl$lambda$0(str2, str, nz9Var);
        }
    }
}
