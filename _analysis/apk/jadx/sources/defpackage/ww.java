package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ww implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ox7 E;
    public final /* synthetic */ float F;

    public /* synthetic */ ww(ox7 ox7Var, float f, byte b) {
        this.D = b;
        this.E = ox7Var;
        this.F = f;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        float f = this.F;
        ox7 ox7Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return ay.ControlsCenter$lambda$0$4(ox7Var, f, ae2Var, iIntValue);
            default:
                return j52.CommonControlsCenter$lambda$0$4(ox7Var, f, ae2Var, iIntValue);
        }
    }
}
