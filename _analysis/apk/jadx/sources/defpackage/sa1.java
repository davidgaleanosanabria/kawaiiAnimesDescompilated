package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sa1 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ long E;
    public final /* synthetic */ fo7 F;
    public final /* synthetic */ ie4 G;

    public /* synthetic */ sa1(long j, fo7 fo7Var, ie4 ie4Var, byte b) {
        this.D = b;
        this.E = j;
        this.F = fo7Var;
        this.G = ie4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return ua1.Button$lambda$2(this.E, this.F, this.G, (ae2) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return ua1.Button$lambda$7(this.E, this.F, this.G, (ae2) obj, iIntValue2);
        }
    }
}
