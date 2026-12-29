package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oya implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ f35 E;
    public final /* synthetic */ String F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ long H;
    public final /* synthetic */ sd4 I;
    public final /* synthetic */ int J;

    public /* synthetic */ oya(f35 f35Var, String str, boolean z, long j, sd4 sd4Var, int i, byte b) {
        this.D = b;
        this.E = f35Var;
        this.F = str;
        this.G = z;
        this.H = j;
        this.I = sd4Var;
        this.J = i;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sya.h(this.E, this.F, this.G, this.H, this.I, (ae2) obj, this.J);
                break;
            default:
                ((Integer) obj2).getClass();
                ifb.b(this.E, this.F, this.G, this.H, this.I, (ae2) obj, this.J);
                break;
        }
        return oabVar;
    }
}
