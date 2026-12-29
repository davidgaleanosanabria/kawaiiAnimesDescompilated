package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xu9 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vo8 E;
    public final /* synthetic */ bg9 F;

    public /* synthetic */ xu9(vo8 vo8Var, bg9 bg9Var, byte b) {
        this.D = b;
        this.E = vo8Var;
        this.F = bg9Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        bg9 bg9Var = this.F;
        vo8 vo8Var = this.E;
        float fFloatValue = ((Float) obj).floatValue();
        switch (b) {
            case 0:
                float f = vo8Var.D - fFloatValue;
                vo8Var.D = f;
                bg9Var.invoke(Float.valueOf(f));
                break;
            default:
                float f2 = vo8Var.D - fFloatValue;
                vo8Var.D = f2;
                bg9Var.invoke(Float.valueOf(f2));
                break;
        }
        return oabVar;
    }
}
