package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class px implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ p70 E;
    public final /* synthetic */ float F;

    public /* synthetic */ px(p70 p70Var, float f, byte b) {
        this.D = b;
        this.E = p70Var;
        this.F = f;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        float f = this.F;
        p70 p70Var = this.E;
        q19 q19Var = (q19) obj;
        ae2 ae2Var = (ae2) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                return ay.ControlsBottomBar$lambda$0$2(p70Var, f, q19Var, ae2Var, iIntValue);
            default:
                return j52.CommonControlsBottomBar$lambda$5$2(p70Var, f, q19Var, ae2Var, iIntValue);
        }
    }
}
