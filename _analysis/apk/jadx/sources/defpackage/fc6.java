package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fc6 {
    public final kg7 D;
    public boolean E;
    public int F = -1;
    public final /* synthetic */ gc6 G;

    public fc6(gc6 gc6Var, kg7 kg7Var) {
        this.G = gc6Var;
        this.D = kg7Var;
    }

    public final void a(boolean z) {
        if (z != this.E) {
            this.E = z;
            int i = z ? 1 : -1;
            gc6 gc6Var = this.G;
            gc6Var.changeActiveCounter(i);
            if (this.E) {
                gc6Var.dispatchingValue(this);
            }
        }
    }

    public boolean c(b96 b96Var) {
        return false;
    }

    public boolean d() {
        return true;
    }

    public void b() {
    }
}
