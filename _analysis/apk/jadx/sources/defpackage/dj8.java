package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dj8 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ mj8 E;
    public final /* synthetic */ boolean F;

    public /* synthetic */ dj8(mj8 mj8Var, boolean z, byte b) {
        this.D = b;
        this.E = mj8Var;
        this.F = z;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        l71 l71Var = (l71) obj;
        ae2 ae2Var = (ae2) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                return fj8.PullToRefreshBox$lambda$0(this.E, this.F, l71Var, ae2Var, iIntValue);
            default:
                return fj8.PullToRefreshBox_gMrHQkA$lambda$0(this.E, this.F, l71Var, ae2Var, iIntValue);
        }
    }
}
