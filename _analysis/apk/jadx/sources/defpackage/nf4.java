package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nf4 extends f1 implements Runnable {
    public gb6 K;

    @Override // defpackage.k1
    public final void b() {
        this.K = null;
    }

    @Override // defpackage.k1
    public final String i() {
        gb6 gb6Var = this.K;
        if (gb6Var == null) {
            return null;
        }
        return "delegate=[" + gb6Var + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        gb6 gb6Var = this.K;
        if (gb6Var != null) {
            m(gb6Var);
        }
    }
}
