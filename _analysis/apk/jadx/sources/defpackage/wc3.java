package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wc3 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ int E;

    public /* synthetic */ wc3(int i, byte b) {
        this.D = b;
        this.E = i;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return wd3.DownloadSelectionActions$lambda$0$0$3$0(this.E, (q19) obj, (ae2) obj2, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj3).intValue();
                return wd3.DownloadSelectionActions$lambda$0$0$1$0(this.E, (q19) obj, (ae2) obj2, iIntValue2);
            case 2:
                int iIntValue3 = ((Integer) obj3).intValue();
                return wd3.DownloadSelectionActions$lambda$0$0$0(this.E, (x16) obj, (ae2) obj2, iIntValue3);
            default:
                int iIntValue4 = ((Integer) obj3).intValue();
                return uq3.PaginationControls$lambda$4$0$0$1(this.E, (q19) obj, (ae2) obj2, iIntValue4);
        }
    }
}
