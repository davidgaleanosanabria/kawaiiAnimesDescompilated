package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class km7 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;

    public /* synthetic */ km7(boolean z, boolean z2, Object obj, Object obj2, byte b) {
        this.D = b;
        this.E = z;
        this.F = z2;
        this.G = obj;
        this.H = obj2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return om7.DecorationBox$lambda$0(this.E, this.F, (ab5) this.G, (dga) this.H, (ae2) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return om7.decorator$lambda$0(this.E, this.F, (ab5) this.G, (dga) this.H, (ae2) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return hh0.AppearanceEditorContent$lambda$13$1$1(this.E, this.F, (h37) this.G, (h37) this.H, (ae2) obj, iIntValue3);
        }
    }
}
