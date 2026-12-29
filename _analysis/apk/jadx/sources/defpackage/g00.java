package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g00 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ Object F;

    public /* synthetic */ g00(Object obj, boolean z, byte b) {
        this.D = b;
        this.F = obj;
        this.E = z;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        boolean z = this.E;
        Object obj4 = this.F;
        switch (b) {
            case 0:
                return h00.drawSelectionHandle$lambda$0((sd4) obj4, z, (zw6) obj, (ae2) obj2, ((Integer) obj3).intValue());
            case 1:
                return hh0.ProfileAvatarAction$lambda$0((iu1) obj4, z, (q19) obj, (ae2) obj2, ((Integer) obj3).intValue());
            case 2:
                return u0b.DownloadCard$lambda$2$3((nc3) obj4, z, (l71) obj, (ae2) obj2, ((Integer) obj3).intValue());
            default:
                return e2b.TvLanguageButton$lambda$0$0((p70) obj4, z, (l71) obj, (ae2) obj2, ((Integer) obj3).intValue());
        }
    }
}
