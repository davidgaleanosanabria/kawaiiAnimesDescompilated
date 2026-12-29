package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ao3 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ sd4 F;

    public /* synthetic */ ao3(boolean z, sd4 sd4Var, byte b) {
        this.D = b;
        this.E = z;
        this.F = sd4Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        sd4 sd4Var = this.F;
        boolean z = this.E;
        vx8 vx8Var = (vx8) obj;
        switch (b) {
            case 0:
                vx8Var.e(!z && ((Boolean) sd4Var.invoke()).booleanValue());
                break;
            case 1:
                vx8Var.c(z ? 1.0f : ((Number) sd4Var.invoke()).floatValue());
                break;
            default:
                vx8Var.c(z ? 1.0f : ((Number) sd4Var.invoke()).floatValue());
                break;
        }
        return oabVar;
    }
}
