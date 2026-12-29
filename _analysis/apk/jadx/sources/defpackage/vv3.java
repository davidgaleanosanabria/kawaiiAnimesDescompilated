package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vv3 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ n60 E;

    public /* synthetic */ vv3(n60 n60Var, byte b) {
        this.D = b;
        this.E = n60Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        n60 n60Var = this.E;
        l71 l71Var = (l71) obj;
        ae2 ae2Var = (ae2) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                return cw3.SharedExploreScreen$lambda$5$20$0(n60Var, l71Var, ae2Var, iIntValue);
            case 1:
                return cw3.SharedExploreScreen$lambda$5$20$1(n60Var, l71Var, ae2Var, iIntValue);
            case 2:
                return cw3.SharedExploreScreen$lambda$5$20$2(n60Var, l71Var, ae2Var, iIntValue);
            case 3:
                return js4.HomeScreen$lambda$10$0$1$0$0$9$1$0(n60Var, l71Var, ae2Var, iIntValue);
            case 4:
                return js4.HomeScreen$lambda$10$0$1$0$0$10$1$0(n60Var, l71Var, ae2Var, iIntValue);
            case 5:
                return tya.TvAnimeListScreen$lambda$6$6$1(n60Var, l71Var, ae2Var, iIntValue);
            default:
                return o0b.TvDirectoryScreen$lambda$4$15$1(n60Var, l71Var, ae2Var, iIntValue);
        }
    }
}
