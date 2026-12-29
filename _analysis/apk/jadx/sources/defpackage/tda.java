package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tda {
    public final qxc a = new qxc();

    public tda(qo6 qo6Var) {
        ((qxc) qo6Var.E).d(vda.a, new qo6(qo6Var, new vu7((Object) this, (byte) 22)));
    }

    public final void a(Object obj) {
        this.a.o(obj);
    }

    public final boolean b(Exception exc) {
        qxc qxcVar = this.a;
        qxcVar.getClass();
        c6c.m(exc, "Exception must not be null");
        synchronized (qxcVar.a) {
            if (qxcVar.c) {
                return false;
            }
            qxcVar.c = true;
            qxcVar.f = exc;
            qxcVar.b.r(qxcVar);
            return true;
        }
    }

    public final void c(Object obj) {
        this.a.p(obj);
    }

    public tda() {
    }
}
