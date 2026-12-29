package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nc0 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ float E;
    public final /* synthetic */ float F;
    public final /* synthetic */ float G;

    public /* synthetic */ nc0(float f, float f2, float f3, byte b) {
        this.D = b;
        this.E = f;
        this.F = f2;
        this.G = f3;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        switch (this.D) {
            case 0:
                return new s51(this.E, this.F, this.G);
            default:
                return new bta(this.E, this.F, this.G);
        }
    }
}
