package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vs3 extends zk2 {
    public static final /* synthetic */ int G = 0;
    public long D;
    public boolean E;
    public aj0 F;

    public final boolean I() {
        aj0 aj0Var = this.F;
        if (aj0Var == null) {
            return false;
        }
        m73 m73Var = (m73) (aj0Var.isEmpty() ? null : aj0Var.removeFirst());
        if (m73Var == null) {
            return false;
        }
        m73Var.run();
        return true;
    }

    public final void i(boolean z) {
        long j = this.D - (z ? 4294967296L : 1L);
        this.D = j;
        if (j > 0 || !this.E) {
            return;
        }
        shutdown();
    }

    public final void k(m73 m73Var) {
        aj0 aj0Var = this.F;
        if (aj0Var == null) {
            aj0Var = new aj0();
            this.F = aj0Var;
        }
        aj0Var.addLast(m73Var);
    }

    public final void l(boolean z) {
        this.D = (z ? 4294967296L : 1L) + this.D;
        if (z) {
            return;
        }
        this.E = true;
    }

    @Override // defpackage.zk2
    public final zk2 limitedParallelism(int i, String str) {
        qh0.k(i);
        return str != null ? new u47(this, str) : this;
    }

    public abstract void shutdown();

    public abstract long t();
}
