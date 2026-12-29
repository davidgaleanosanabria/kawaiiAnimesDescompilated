package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class na8 implements ge4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ String E;
    public final /* synthetic */ vd4 F;
    public final /* synthetic */ sd4 G;
    public final /* synthetic */ int H;

    public /* synthetic */ na8(String str, int i, sd4 sd4Var, vd4 vd4Var) {
        this.E = str;
        this.H = i;
        this.G = sd4Var;
        this.F = vd4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return ta8.ProfileColorPickerDialog$lambda$0(this.E, this.H, this.G, this.F, (ae2) obj, iIntValue);
            default:
                ((Integer) obj2).getClass();
                n99.x(this.E, this.F, this.G, (ae2) obj, this.H);
                return oab.a;
        }
    }

    public /* synthetic */ na8(String str, vd4 vd4Var, sd4 sd4Var, int i) {
        this.E = str;
        this.F = vd4Var;
        this.G = sd4Var;
        this.H = i;
    }
}
