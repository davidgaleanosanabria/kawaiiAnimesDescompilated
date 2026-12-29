package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qn9 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ float F;

    public /* synthetic */ qn9(Object obj, float f, byte b) {
        this.D = b;
        this.E = obj;
        this.F = f;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        float f = this.F;
        Object obj = this.E;
        switch (b) {
            case 0:
                return Float.valueOf(((q03) obj).s0(f));
            case 1:
                return Float.valueOf(((q03) obj).s0(f));
            default:
                ((vd4) obj).invoke(Float.valueOf(f));
                return oab.a;
        }
    }
}
