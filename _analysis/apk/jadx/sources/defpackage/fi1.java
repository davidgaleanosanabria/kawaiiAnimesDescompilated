package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fi1 {
    public Object a;
    public hi1 b;
    public bv8 c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        hi1 hi1Var = this.b;
        if (hi1Var == null || !hi1Var.E.i(obj)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void b(Throwable th) {
        this.d = true;
        hi1 hi1Var = this.b;
        if (hi1Var == null || !hi1Var.E.j(th)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        bv8 bv8Var;
        hi1 hi1Var = this.b;
        if (hi1Var != null && !hi1Var.E.isDone()) {
            hi1Var.a(new v0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
        }
        if (this.d || (bv8Var = this.c) == null) {
            return;
        }
        bv8Var.i(null);
    }
}
