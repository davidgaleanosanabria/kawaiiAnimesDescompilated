package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class by0 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ o67 E;

    public /* synthetic */ by0(o67 o67Var, byte b) {
        this.D = b;
        this.E = o67Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        o67 o67Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return dy0.rememberBackStackAwareLifecycleNavEntryDecorator$lambda$1$1(o67Var, ae2Var, iIntValue);
            case 1:
                return q39._init_$lambda$1$0(o67Var, ae2Var, iIntValue);
            case 2:
                return d69._init_$lambda$1$1(o67Var, ae2Var, iIntValue);
            default:
                return gnb._init_$lambda$1$0(o67Var, ae2Var, iIntValue);
        }
    }
}
