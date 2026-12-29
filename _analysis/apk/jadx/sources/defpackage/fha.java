package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fha implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ sd4 E;
    public final /* synthetic */ h37 F;

    public /* synthetic */ fha(sd4 sd4Var, h37 h37Var, byte b) {
        this.D = b;
        this.E = sd4Var;
        this.F = h37Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        h37 h37Var = this.F;
        sd4 sd4Var = this.E;
        switch (b) {
            case 0:
                jr9 jr9Var = (jr9) obj;
                float fFloatValue = ((Number) sd4Var.invoke()).floatValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jr9Var.a >> 32)) * fFloatValue;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jr9Var.a & 4294967295L)) * fFloatValue;
                if (Float.intBitsToFloat((int) (((jr9) h37Var.getValue()).a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((jr9) h37Var.getValue()).a & 4294967295L)) != fIntBitsToFloat2) {
                    h37Var.setValue(new jr9((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                }
                break;
            default:
                aa4 aa4Var = (aa4) obj;
                aa4Var.getClass();
                h37Var.setValue(Boolean.valueOf(aa4Var.b()));
                if (aa4Var.b()) {
                    sd4Var.invoke();
                }
                break;
        }
        return oabVar;
    }
}
