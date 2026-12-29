package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eq3 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vd4 E;

    public /* synthetic */ eq3(vd4 vd4Var, byte b) {
        this.D = b;
        this.E = vd4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        vd4 vd4Var = this.E;
        switch (b) {
            case 0:
                return uq3.EpisodeNumberSearch$lambda$0(vd4Var, (ae2) obj, ((Integer) obj2).intValue());
            case 1:
                ((Integer) obj2).getClass();
                return (xl4) vd4Var.invoke((l16) obj);
            default:
                vd4Var.invoke(obj);
                return oab.a;
        }
    }
}
