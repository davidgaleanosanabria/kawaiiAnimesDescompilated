package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u99 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ba9 E;
    public final /* synthetic */ vd4 F;
    public final /* synthetic */ sd4 G;

    public /* synthetic */ u99(ba9 ba9Var, vd4 vd4Var, sd4 sd4Var, byte b) {
        this.D = b;
        this.E = ba9Var;
        this.F = vd4Var;
        this.G = sd4Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return y99.DesktopSearchLayout$lambda$6$1(this.E, this.F, this.G, (y50) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return y99.MobileSearchLayout$lambda$8(this.E, this.F, this.G, (h12) obj, (ae2) obj2, iIntValue2);
        }
    }
}
