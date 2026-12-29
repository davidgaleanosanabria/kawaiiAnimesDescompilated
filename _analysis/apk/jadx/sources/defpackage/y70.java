package defpackage;

import com.darkdeveloper.kawaiianimes.db.AnimeQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y70 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ge4 E;
    public final /* synthetic */ AnimeQueries F;

    public /* synthetic */ y70(ge4 ge4Var, AnimeQueries animeQueries, byte b) {
        this.D = b;
        this.E = ge4Var;
        this.F = animeQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        AnimeQueries animeQueries = this.F;
        ge4 ge4Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return AnimeQueries.selectLanguagesForAnimes$lambda$0(ge4Var, animeQueries, lz9Var);
            default:
                return AnimeQueries.selectPostersByExactName$lambda$0(ge4Var, animeQueries, lz9Var);
        }
    }
}
