package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l5b implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Integer E;

    public /* synthetic */ l5b(Integer num, byte b) {
        this.D = b;
        this.E = num;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        int iIntValue;
        byte b = this.D;
        Integer num = this.E;
        switch (b) {
            case 0:
                iIntValue = num.intValue();
                break;
            default:
                iIntValue = num.intValue();
                break;
        }
        return Float.valueOf(iIntValue / 100.0f);
    }
}
