package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ob8 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ueb E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ int G;
    public final /* synthetic */ sd4 H;
    public final /* synthetic */ sd4 I;
    public final /* synthetic */ sd4 J;
    public final /* synthetic */ sd4 K;
    public final /* synthetic */ sd4 L;
    public final /* synthetic */ sd4 M;
    public final /* synthetic */ boolean N;
    public final /* synthetic */ int O;

    public /* synthetic */ ob8(ueb uebVar, boolean z, int i, sd4 sd4Var, sd4 sd4Var2, sd4 sd4Var3, sd4 sd4Var4, sd4 sd4Var5, sd4 sd4Var6, boolean z2, int i2, byte b) {
        this.D = b;
        this.E = uebVar;
        this.F = z;
        this.G = i;
        this.H = sd4Var;
        this.I = sd4Var2;
        this.J = sd4Var3;
        this.K = sd4Var4;
        this.L = sd4Var5;
        this.M = sd4Var6;
        this.N = z2;
        this.O = i2;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return lc8.DesktopProfileHero$lambda$0(this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, (h12) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return lc8.DesktopProfileHero$lambda$0$0(this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, (p71) obj, (ae2) obj2, iIntValue2);
        }
    }
}
