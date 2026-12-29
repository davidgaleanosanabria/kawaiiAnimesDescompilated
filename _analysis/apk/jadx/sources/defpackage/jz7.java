package defpackage;

import com.darkdeveloper.kawaiianimes.db.PlayerQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jz7 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ le4 E;
    public final /* synthetic */ PlayerQueries F;

    public /* synthetic */ jz7(le4 le4Var, PlayerQueries playerQueries, byte b) {
        this.D = b;
        this.E = le4Var;
        this.F = playerQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        PlayerQueries playerQueries = this.F;
        le4 le4Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return PlayerQueries.selectById$lambda$0(le4Var, playerQueries, lz9Var);
            case 1:
                return PlayerQueries.selectByEpisodeAndLanguage$lambda$0(le4Var, playerQueries, lz9Var);
            default:
                return PlayerQueries.selectByEpisodeId$lambda$0(le4Var, playerQueries, lz9Var);
        }
    }
}
