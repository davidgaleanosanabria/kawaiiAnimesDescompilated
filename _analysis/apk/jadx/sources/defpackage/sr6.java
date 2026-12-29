package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sr6 implements eh2 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ci3 E;
    public final /* synthetic */ wc6 F;
    public final /* synthetic */ dp6 G;

    public /* synthetic */ sr6(ci3 ci3Var, wc6 wc6Var, dp6 dp6Var, byte b) {
        this.D = b;
        this.E = ci3Var;
        this.F = wc6Var;
        this.G = dp6Var;
    }

    @Override // defpackage.eh2
    public final void accept(Object obj) {
        byte b = this.D;
        dp6 dp6Var = this.G;
        wc6 wc6Var = this.F;
        ci3 ci3Var = this.E;
        vr6 vr6Var = (vr6) obj;
        switch (b) {
            case 0:
                vr6Var.n(ci3Var.a, ci3Var.b, wc6Var, dp6Var);
                break;
            default:
                vr6Var.l(ci3Var.a, ci3Var.b, wc6Var, dp6Var);
                break;
        }
    }
}
