package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wg0 implements ie4 {
    public final /* synthetic */ byte D = 1;
    public final /* synthetic */ int E;
    public final /* synthetic */ String F;

    public /* synthetic */ wg0(int i, String str) {
        this.E = i;
        this.F = str;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        String str = this.F;
        int i = this.E;
        switch (b) {
            case 0:
                return hh0.AppearanceEditorContent$lambda$13$1$1$0$2$0$0$3(str, i, (q19) obj, (ae2) obj2, ((Integer) obj3).intValue());
            default:
                return lc8.ProfileStats$lambda$0(i, str, (h12) obj, (ae2) obj2, ((Integer) obj3).intValue());
        }
    }

    public /* synthetic */ wg0(String str, int i) {
        this.F = str;
        this.E = i;
    }
}
