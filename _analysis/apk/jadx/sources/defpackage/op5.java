package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class op5 implements ie4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ long E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ String G;
    public final /* synthetic */ Object H;

    public /* synthetic */ op5(n60 n60Var, String str, long j, ie4 ie4Var) {
        this.F = n60Var;
        this.G = str;
        this.E = j;
        this.H = ie4Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        Object obj4 = this.H;
        Object obj5 = this.F;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return rp5.InfoCard_Bx497Mc$lambda$0((f35) obj5, this.E, this.G, (String) obj4, (h12) obj, (ae2) obj2, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj3).intValue();
                return lc8.QuickActionCard_w0dp6WY$lambda$0((iu1) obj4, this.E, (f35) obj5, this.G, (h12) obj, (ae2) obj2, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj3).intValue();
                return hya.TvAnimeCard_CbYOaug$lambda$6((n60) obj5, this.G, this.E, (ie4) obj4, (l71) obj, (ae2) obj2, iIntValue3);
        }
    }

    public /* synthetic */ op5(iu1 iu1Var, long j, f35 f35Var, String str) {
        this.H = iu1Var;
        this.E = j;
        this.F = f35Var;
        this.G = str;
    }

    public /* synthetic */ op5(f35 f35Var, long j, String str, String str2) {
        this.F = f35Var;
        this.E = j;
        this.G = str;
        this.H = str2;
    }
}
