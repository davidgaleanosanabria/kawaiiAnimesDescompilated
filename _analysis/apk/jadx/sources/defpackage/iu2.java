package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iu2 extends yw6 implements xg3 {
    public final ab5 R;
    public boolean S;
    public boolean T;
    public boolean U;

    public iu2(ab5 ab5Var) {
        this.R = ab5Var;
    }

    @Override // defpackage.xg3
    public final void D0(jz5 jz5Var) {
        jz5Var.a();
        yj1 yj1Var = jz5Var.D;
        if (this.S) {
            zg3.U(jz5Var, k02.b(0.3f, -72057594037927936L), 0L, yj1Var.g(), 0.0f, null, null, 122);
        } else if (this.T || this.U) {
            zg3.U(jz5Var, k02.b(0.1f, -72057594037927936L), 0L, yj1Var.g(), 0.0f, null, null, 122);
        }
    }

    @Override // defpackage.yw6
    public final void f1() {
        q61.O(b1(), null, null, new rw9(this, null, (byte) 22), 3);
    }
}
