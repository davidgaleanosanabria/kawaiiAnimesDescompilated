package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g2c extends y5c {
    public final /* synthetic */ byte E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g2c(byte b) {
        super((byte) 10);
        this.E = b;
    }

    @Override // defpackage.y5c
    public final /* synthetic */ Object F0() {
        switch (this.E) {
            case 0:
                return new i2c();
            case 1:
                return new m2c();
            case 2:
                return new xzc();
            default:
                return new b0d();
        }
    }
}
