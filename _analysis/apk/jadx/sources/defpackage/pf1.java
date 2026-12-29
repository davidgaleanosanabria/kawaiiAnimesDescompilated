package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pf1 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;

    public /* synthetic */ pf1(byte b, boolean z) {
        this.D = b;
        this.E = z;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        boolean z = this.E;
        switch (b) {
            case 0:
                return qf1.CacheClearDialog$lambda$2(z, ae2Var, iIntValue);
            case 1:
                return qf1.CacheClearDialog$lambda$3(z, ae2Var, iIntValue);
            case 2:
                return uq3.PaginationControls$lambda$4$1$0(z, ae2Var, iIntValue);
            case 3:
                return uq3.PaginationControls$lambda$4$1$1(z, ae2Var, iIntValue);
            default:
                return y99.SearchInputBar$lambda$3$0$1(z, ae2Var, iIntValue);
        }
    }
}
