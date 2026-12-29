package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vf3 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vo8 E;

    public /* synthetic */ vf3(vo8 vo8Var, byte b) {
        this.D = b;
        this.E = vo8Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        vo8 vo8Var = this.E;
        l38 l38Var = (l38) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        switch (b) {
            case 0:
                l38Var.a();
                vo8Var.D = fFloatValue;
                break;
            default:
                vo8Var.D = fFloatValue;
                l38Var.a();
                break;
        }
        return oabVar;
    }
}
