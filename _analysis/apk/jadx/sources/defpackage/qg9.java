package defpackage;

import com.darkdeveloper.kawaiianimes.db.ServerQueries;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qg9 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ke4 E;
    public final /* synthetic */ ServerQueries F;

    public /* synthetic */ qg9(ke4 ke4Var, ServerQueries serverQueries, byte b) {
        this.D = b;
        this.E = ke4Var;
        this.F = serverQueries;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        ServerQueries serverQueries = this.F;
        ke4 ke4Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return ServerQueries.selectAll$lambda$0(ke4Var, serverQueries, lz9Var);
            default:
                return ServerQueries.selectById$lambda$0(ke4Var, serverQueries, lz9Var);
        }
    }
}
