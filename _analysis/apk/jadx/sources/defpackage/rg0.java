package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rg0 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ boolean G;

    public /* synthetic */ rg0(byte b, Object obj, boolean z, boolean z2) {
        this.D = b;
        this.E = z;
        this.F = obj;
        this.G = z2;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return hh0.AppearanceEditorContent$lambda$13$1$2$0$0$3$0(this.E, (h37) this.F, this.G, (h84) obj, (ae2) obj2, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj3).intValue();
                return hh0.AppearanceEditorContent$lambda$13$1$2$0$0$3(this.E, (h37) this.F, this.G, (r06) obj, (ae2) obj2, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj3).intValue();
                return k68.PremiumDeviceConflictDialog$lambda$12$1(this.E, (h78) this.F, this.G, (q19) obj, (ae2) obj2, iIntValue3);
        }
    }
}
