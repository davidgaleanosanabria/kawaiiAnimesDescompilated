package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yi8 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ long F;
    public final /* synthetic */ Object G;

    public /* synthetic */ yi8(boolean z, long j, Object obj, byte b) {
        this.D = b;
        this.E = z;
        this.F = j;
        this.G = obj;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        Object obj4 = this.G;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return aj8.Indicator_2poqoh4$lambda$0(this.E, this.F, (mj8) obj4, (l71) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return kza.TvAuthButton_T042LqI$lambda$2(this.E, this.F, (String) obj4, (l71) obj, (ae2) obj2, iIntValue2);
        }
    }
}
