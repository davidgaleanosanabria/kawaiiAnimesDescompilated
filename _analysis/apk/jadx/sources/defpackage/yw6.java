package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yw6 implements jz2 {
    public ij2 E;
    public int F;
    public yw6 H;
    public yw6 I;
    public mg7 J;
    public hc7 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public ve2 P;
    public boolean Q;
    public yw6 D = this;
    public int G = -1;

    public final hl2 b1() {
        ij2 ij2Var = this.E;
        if (ij2Var != null) {
            return ij2Var;
        }
        ij2 ij2VarA = t6b.a(((fl) sm2.Q(this)).getCoroutineContext().plus(new zf5((xf5) ((fl) sm2.Q(this)).getCoroutineContext().get(mj4.U))));
        this.E = ij2VarA;
        return ij2VarA;
    }

    public boolean c1() {
        return !(this instanceof ly0);
    }

    public void d1() {
        if (this.Q) {
            m75.c("node attached multiple times");
        }
        if (this.K == null) {
            m75.c("attach invoked on a node without a coordinator");
        }
        this.Q = true;
        this.N = true;
    }

    public void e1() {
        if (!this.Q) {
            m75.c("Cannot detach a node that is not attached");
        }
        if (this.N) {
            m75.c("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.O) {
            m75.c("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.Q = false;
        ij2 ij2Var = this.E;
        if (ij2Var != null) {
            t6b.h(ij2Var, new cx6("The Modifier.Node was detached", (byte) 1));
            this.E = null;
        }
    }

    public void i1() {
        if (!this.Q) {
            m75.c("reset() called on an unattached node");
        }
        h1();
    }

    public void j1() {
        if (!this.Q) {
            m75.c("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.N) {
            m75.c("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.N = false;
        f1();
        this.O = true;
    }

    public void k1() {
        if (!this.Q) {
            m75.c("node detached multiple times");
        }
        if (this.K == null) {
            m75.c("detach invoked on a node without a coordinator");
        }
        if (!this.O) {
            m75.c("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.O = false;
        ve2 ve2Var = this.P;
        if (ve2Var != null) {
            ve2Var.invoke();
        }
        g1();
    }

    public void l1(yw6 yw6Var) {
        this.D = yw6Var;
    }

    public void m1(hc7 hc7Var) {
        this.K = hc7Var;
    }

    public void f1() {
    }

    public void g1() {
    }

    public void h1() {
    }
}
