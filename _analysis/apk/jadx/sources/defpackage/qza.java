package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qza implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ String F;

    public /* synthetic */ qza(byte b, String str, boolean z) {
        this.D = b;
        this.E = z;
        this.F = str;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        l71 l71Var = (l71) obj;
        ae2 ae2Var = (ae2) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                return yza.TvDownloadDialogButton$lambda$2(this.E, this.F, l71Var, ae2Var, iIntValue);
            case 1:
                return yza.TvDownloadRangeChoice$lambda$0(this.E, this.F, l71Var, ae2Var, iIntValue);
            case 2:
                return yza.TvDownloadChoice$lambda$0(this.E, this.F, l71Var, ae2Var, iIntValue);
            case 3:
                return o0b.TvCategoryChip$lambda$1(this.E, this.F, l71Var, ae2Var, iIntValue);
            case 4:
                return m3b.TvDialogButton$lambda$1(this.E, this.F, l71Var, ae2Var, iIntValue);
            default:
                return m3b.TvDialogOption$lambda$5(this.E, this.F, l71Var, ae2Var, iIntValue);
        }
    }
}
