package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iya implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ f35 E;
    public final /* synthetic */ String F;

    public /* synthetic */ iya(f35 f35Var, String str, byte b) {
        this.D = b;
        this.E = f35Var;
        this.F = str;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        String str = this.F;
        f35 f35Var = this.E;
        l71 l71Var = (l71) obj;
        ae2 ae2Var = (ae2) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                return sya.TvPrimaryButton$lambda$1(f35Var, str, l71Var, ae2Var, iIntValue);
            case 1:
                return e2b.TvActionButton$lambda$1(f35Var, str, l71Var, ae2Var, iIntValue);
            case 2:
                return f4b.TvSeekButton$lambda$1(f35Var, str, l71Var, ae2Var, iIntValue);
            default:
                return o5b.TvUpdateButton$lambda$0(f35Var, str, l71Var, ae2Var, iIntValue);
        }
    }
}
