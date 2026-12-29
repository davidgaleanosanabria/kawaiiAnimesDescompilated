package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zc3 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ int E;
    public final /* synthetic */ int F;
    public final /* synthetic */ long G;
    public final /* synthetic */ Long H;

    public /* synthetic */ zc3(int i, int i2, long j, Long l, byte b) {
        this.D = b;
        this.E = i;
        this.F = i2;
        this.G = j;
        this.H = l;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return wd3.DownloadsHeader$lambda$0(this.E, this.F, this.G, this.H, (h12) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return wd3.DownloadsListContent$lambda$1$0$0$0(this.E, this.F, this.G, this.H, (x16) obj, (ae2) obj2, iIntValue2);
        }
    }
}
