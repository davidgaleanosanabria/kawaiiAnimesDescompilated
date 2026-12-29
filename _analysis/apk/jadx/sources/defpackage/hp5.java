package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hp5 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ int F;

    public /* synthetic */ hp5(boolean z, int i, byte b) {
        this.D = b;
        this.E = z;
        this.F = i;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return rp5.EarnPointSection$lambda$0$0$1(this.E, this.F, (y50) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return h0b.TvFollowedFilterChip$lambda$1(this.E, this.F, (l71) obj, (ae2) obj2, iIntValue2);
        }
    }
}
