package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zs1 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ long E;
    public final /* synthetic */ Object F;

    public /* synthetic */ zs1(long j, mj8 mj8Var) {
        this.D = (byte) 2;
        this.E = j;
        this.F = mj8Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        Object obj4 = this.F;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return ht1.AnimatingChipContent_lRyMtFw$lambda$0$0$2$0((ge4) obj4, this.E, (y50) obj, (ae2) obj2, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj3).intValue();
                return j52.CommonControlsBottomBar$lambda$5$6$1((String) obj4, this.E, (q19) obj, (ae2) obj2, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj3).intValue();
                return aj8.Indicator_2poqoh4$lambda$0$0(this.E, (mj8) obj4, ((Boolean) obj).booleanValue(), (ae2) obj2, iIntValue3);
        }
    }

    public /* synthetic */ zs1(Object obj, long j, byte b) {
        this.D = b;
        this.F = obj;
        this.E = j;
    }
}
