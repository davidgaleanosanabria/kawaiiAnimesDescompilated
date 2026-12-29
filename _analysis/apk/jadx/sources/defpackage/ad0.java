package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ad0 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ he4 G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ boolean J;

    public /* synthetic */ ad0(boolean z, p87 p87Var, boolean z2, boolean z3, ge4 ge4Var, x0a x0aVar) {
        this.D = (byte) 2;
        this.E = z;
        this.F = p87Var;
        this.I = z2;
        this.J = z3;
        this.G = ge4Var;
        this.H = x0aVar;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        Object obj3 = this.H;
        he4 he4Var = this.G;
        Object obj4 = this.F;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return ed0.App$lambda$2(this.E, (String) obj4, (sd4) he4Var, (sd4) obj3, this.I, this.J, (ae2) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return ed0.App$lambda$2$0(this.E, (String) obj4, (sd4) he4Var, (sd4) obj3, this.I, this.J, (ae2) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return a97.AnimatedNavigationItem_j37qMnw$lambda$5$3(this.E, (p87) obj4, this.I, this.J, (ge4) he4Var, (x0a) obj3, (ae2) obj, iIntValue3);
        }
    }

    public /* synthetic */ ad0(boolean z, String str, sd4 sd4Var, sd4 sd4Var2, boolean z2, boolean z3, byte b) {
        this.D = b;
        this.E = z;
        this.F = str;
        this.G = sd4Var;
        this.H = sd4Var2;
        this.I = z2;
        this.J = z3;
    }
}
