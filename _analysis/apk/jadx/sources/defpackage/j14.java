package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j14 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ String F;

    public /* synthetic */ j14(String str, String str2, byte b) {
        this.D = b;
        this.E = str;
        this.F = str2;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        String str = this.F;
        String str2 = this.E;
        switch (b) {
            case 0:
                return k14.FilterableGridHeader$lambda$4$0$0$0(str2, str, (ge4) obj, (ae2) obj2, ((Integer) obj3).intValue());
            case 1:
                return l2b.TvFilterableHeader$lambda$4$0$1$0$4(str2, str, (ge4) obj, (ae2) obj2, ((Integer) obj3).intValue());
            case 2:
                return b4b.TvEditField_bMI7OdM$lambda$4$3(str2, str, (ge4) obj, (ae2) obj2, ((Integer) obj3).intValue());
            case 3:
                return a5b.TvSearchField$lambda$5$0$2(str2, str, (ge4) obj, (ae2) obj2, ((Integer) obj3).intValue());
            default:
                return f5b.TvSettingsSelector$lambda$5(str2, str, (l71) obj, (ae2) obj2, ((Integer) obj3).intValue());
        }
    }
}
