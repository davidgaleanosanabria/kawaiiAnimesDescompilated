package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lm6 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ o8b E;
    public final /* synthetic */ ge4 F;

    public /* synthetic */ lm6(o8b o8bVar, ge4 ge4Var, byte b) {
        this.D = b;
        this.E = o8bVar;
        this.F = ge4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return om6.MaterialTheme$lambda$1(this.E, this.F, ae2Var, iIntValue);
            default:
                return om6.MaterialTheme$lambda$1$0(this.E, this.F, ae2Var, iIntValue);
        }
    }
}
