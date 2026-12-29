package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ly8 extends q1 {
    public int F;
    public int G;
    public final /* synthetic */ my8 H;

    public ly8(my8 my8Var) {
        this.H = my8Var;
        this.F = my8Var.G;
        this.G = my8Var.F;
    }

    @Override // defpackage.q1
    public final void a() {
        int i = this.F;
        if (i == 0) {
            this.D = (byte) 2;
            return;
        }
        my8 my8Var = this.H;
        Object[] objArr = my8Var.D;
        int i2 = this.G;
        this.E = objArr[i2];
        this.D = (byte) 1;
        this.G = (i2 + 1) % my8Var.E;
        this.F = i - 1;
    }
}
