package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class os6 implements kg7 {
    public final gc6 D;
    public final kg7 E;
    public int F = -1;

    public os6(gc6 gc6Var, kg7 kg7Var) {
        this.D = gc6Var;
        this.E = kg7Var;
    }

    @Override // defpackage.kg7
    public final void onChanged(Object obj) {
        int i = this.F;
        gc6 gc6Var = this.D;
        if (i != gc6Var.getVersion()) {
            this.F = gc6Var.getVersion();
            this.E.onChanged(obj);
        }
    }
}
