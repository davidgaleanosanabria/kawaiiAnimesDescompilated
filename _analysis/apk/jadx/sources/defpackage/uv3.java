package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uv3 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ g90 E;

    public /* synthetic */ uv3(g90 g90Var, byte b) {
        this.D = b;
        this.E = g90Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        g90 g90Var = this.E;
        l71 l71Var = (l71) obj;
        ae2 ae2Var = (ae2) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                return cw3.SharedExploreScreen$lambda$5$10$0(g90Var, l71Var, ae2Var, iIntValue);
            case 1:
                return js4.HomeScreen$lambda$10$0$1$0$0$6$1$0(g90Var, l71Var, ae2Var, iIntValue);
            default:
                return js4.HomeScreen$lambda$10$0$1$0$0$7$1$0(g90Var, l71Var, ae2Var, iIntValue);
        }
    }
}
