package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ql2 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ int E;

    public /* synthetic */ ql2(int i, byte b) {
        this.D = b;
        this.E = i;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        int i = this.E;
        switch (b) {
            case 0:
            default:
                return Float.valueOf(1.0f - (i / 10.0f));
            case 1:
                return Integer.valueOf(i);
            case 2:
                return new r79(i);
        }
    }
}
