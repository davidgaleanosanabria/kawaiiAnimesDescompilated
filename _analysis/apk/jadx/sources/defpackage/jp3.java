package defpackage;

import com.darkdeveloper.kawaiianimes.db.EpisodeQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jp3 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ EpisodeQueries E;
    public final /* synthetic */ int F;
    public final /* synthetic */ int G;
    public final /* synthetic */ int H;
    public final /* synthetic */ String I;
    public final /* synthetic */ String J;

    public /* synthetic */ jp3(EpisodeQueries episodeQueries, int i, int i2, int i3, String str, String str2) {
        this.D = (byte) 1;
        this.E = episodeQueries;
        this.F = i;
        this.G = i2;
        this.H = i3;
        this.I = str;
        this.J = str2;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        switch (this.D) {
            case 0:
                return EpisodeQueries.upsert$lambda$0$0(this.E, this.F, this.G, this.I, this.J, this.H, (nz9) obj);
            case 1:
                return EpisodeQueries.upsert$lambda$0$1(this.E, this.F, this.G, this.H, this.I, this.J, (nz9) obj);
            default:
                return EpisodeQueries.upsert$lambda$0(this.E, this.F, this.G, this.I, this.J, this.H, (yua) obj);
        }
    }

    public /* synthetic */ jp3(EpisodeQueries episodeQueries, int i, int i2, String str, String str2, int i3, byte b) {
        this.D = b;
        this.E = episodeQueries;
        this.F = i;
        this.G = i2;
        this.I = str;
        this.J = str2;
        this.H = i3;
    }
}
