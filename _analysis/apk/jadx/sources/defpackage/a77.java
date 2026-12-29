package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a77 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ he4 H;
    public final /* synthetic */ Object I;

    public /* synthetic */ a77(String str, boolean z, sd4 sd4Var, sd4 sd4Var2, boolean z2) {
        this.D = (byte) 2;
        this.I = str;
        this.E = z;
        this.G = sd4Var;
        this.H = sd4Var2;
        this.F = z2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        he4 he4Var = this.H;
        Object obj3 = this.G;
        Object obj4 = this.I;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return d77.NavigationBarItem$lambda$2$0((t67) obj4, this.E, this.F, (r14) obj3, (ge4) he4Var, (ae2) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return e97.NavigationRailItem$lambda$2$0((c97) obj4, this.E, this.F, (r14) obj3, (ge4) he4Var, (ae2) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return y99.SearchInputBar$lambda$3((String) obj4, this.E, (sd4) obj3, (sd4) he4Var, this.F, (ae2) obj, iIntValue3);
        }
    }

    public /* synthetic */ a77(Object obj, boolean z, boolean z2, r14 r14Var, ge4 ge4Var, byte b) {
        this.D = b;
        this.I = obj;
        this.E = z;
        this.F = z2;
        this.G = r14Var;
        this.H = ge4Var;
    }
}
