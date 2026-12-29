package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nya implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ f35 F;
    public final /* synthetic */ String G;

    public /* synthetic */ nya(boolean z, f35 f35Var, String str, byte b) {
        this.D = b;
        this.E = z;
        this.F = f35Var;
        this.G = str;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return sya.TvCircleButton_ww6aTOc$lambda$0$1(this.E, this.F, this.G, (l71) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return d1b.TvSmallButton$lambda$2(this.E, this.F, this.G, (l71) obj, (ae2) obj2, iIntValue2);
        }
    }
}
