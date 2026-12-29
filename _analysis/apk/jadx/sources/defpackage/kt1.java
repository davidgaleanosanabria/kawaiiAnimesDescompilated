package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kt1 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ float E;

    public /* synthetic */ kt1(float f, byte b) {
        this.D = b;
        this.E = f;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return lt1.ChristmasBethlehemSky$lambda$1(this.E, (p71) obj, (ae2) obj2, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj3).intValue();
                return rl2.CountdownOverlay_egy_3UM$lambda$0$0$2$0(this.E, (q19) obj, (ae2) obj2, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj3).intValue();
                return rl2.CountdownOverlay_egy_3UM$lambda$0$0$2$1(this.E, (q19) obj, (ae2) obj2, iIntValue3);
        }
    }
}
