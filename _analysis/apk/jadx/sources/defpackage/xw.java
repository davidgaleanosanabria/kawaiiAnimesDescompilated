package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xw implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ float E;

    public /* synthetic */ xw(float f, byte b) {
        this.D = b;
        this.E = f;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        float f = this.E;
        switch (b) {
            case 0:
                return ay.ControlsCenter$lambda$0$6(f, ae2Var, iIntValue);
            case 1:
                return ay.ControlsTopBar$lambda$0$0$0(f, ae2Var, iIntValue);
            case 2:
                return ay.ControlsTopBar$lambda$0$1$0(f, ae2Var, iIntValue);
            case 3:
                return ay.ControlsBottomBar$lambda$0$1(f, ae2Var, iIntValue);
            case 4:
                return ay.ControlsTopBar$lambda$0$1$1(f, ae2Var, iIntValue);
            case 5:
                return ay.ControlsCenter$lambda$0$1(f, ae2Var, iIntValue);
            case 6:
                return ay.ControlsCenter$lambda$0$2(f, ae2Var, iIntValue);
            case 7:
                return j52.CommonControlsCenter$lambda$0$1(f, ae2Var, iIntValue);
            case 8:
                return j52.CommonControlsCenter$lambda$0$2(f, ae2Var, iIntValue);
            case 9:
                return j52.CommonControlsCenter$lambda$0$6(f, ae2Var, iIntValue);
            case 10:
                return j52.CommonControlsTopBar$lambda$0$2$0(f, ae2Var, iIntValue);
            case 11:
                return j52.CommonControlsTopBar$lambda$0$2$1(f, ae2Var, iIntValue);
            case 12:
                return j52.PlayerSkipIntroOutroButton$lambda$2(f, ae2Var, iIntValue);
            case 13:
                return j52.CommonControlsBottomBar$lambda$5$0(f, ae2Var, iIntValue);
            default:
                return j52.CommonControlsBottomBar$lambda$5$1(f, ae2Var, iIntValue);
        }
    }
}
