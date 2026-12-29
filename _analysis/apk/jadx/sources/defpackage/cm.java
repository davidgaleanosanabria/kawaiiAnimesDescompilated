package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cm implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ long E;
    public final /* synthetic */ Object F;

    public /* synthetic */ cm(long j, zw6 zw6Var) {
        this.D = (byte) 0;
        this.E = j;
        this.F = zw6Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        long j = this.E;
        Object obj3 = this.F;
        switch (b) {
            case 0:
                return gm.CursorHandle_USBMPiE$lambda$1(j, (zw6) obj3, (ae2) obj, ((Integer) obj2).intValue());
            case 1:
                return r60.AnimeBanner$lambda$0$2$2$0$0((String) obj3, j, (ae2) obj, ((Integer) obj2).intValue());
            default:
                return mkb.rememberVectorPainter_vIP8VLU$lambda$2$0$0((je4) obj3, j, (ae2) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ cm(Object obj, long j, byte b) {
        this.D = b;
        this.F = obj;
        this.E = j;
    }
}
