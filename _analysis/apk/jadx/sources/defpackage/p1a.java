package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p1a implements o1a {
    public final ul0 D = new ul0(0);

    static {
        int i = ul0.D;
    }

    public final boolean b(int i) {
        return (this.D.get() & i) != 0;
    }

    public final void d(int i) {
        ul0 ul0Var;
        int i2;
        do {
            ul0Var = this.D;
            i2 = ul0Var.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!ul0Var.compareAndSet(i2, i2 | i));
    }
}
