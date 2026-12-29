package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oa1 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ fo7 E;
    public final /* synthetic */ ie4 F;

    public /* synthetic */ oa1(fo7 fo7Var, ie4 ie4Var, byte b) {
        this.D = b;
        this.E = fo7Var;
        this.F = ie4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return ua1.Button$lambda$2$0(this.E, this.F, ae2Var, iIntValue);
            case 1:
                return ua1.Button$lambda$7$0(this.E, this.F, ae2Var, iIntValue);
            default:
                return ta1.ButtonImpl_TCVpFMg$lambda$1$0(this.E, this.F, ae2Var, iIntValue);
        }
    }
}
