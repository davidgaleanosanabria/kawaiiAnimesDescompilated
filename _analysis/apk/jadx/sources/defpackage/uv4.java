package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uv4 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;

    public /* synthetic */ uv4(byte b, boolean z) {
        this.D = b;
        this.E = z;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        boolean z = this.E;
        switch (b) {
            case 0:
                return Boolean.valueOf(z);
            case 1:
                return new zh7((byte) 3, z);
            case 2:
                return new zh7((byte) 7, z);
            default:
                return new zh7((byte) 4, z);
        }
    }
}
