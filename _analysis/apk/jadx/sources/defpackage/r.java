package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r extends j84 implements Runnable {
    public static final /* synthetic */ int O = 0;
    public gb6 L;
    public Class M;
    public Object N;

    public r(gb6 gb6Var, Class cls, Object obj) {
        this.L = gb6Var;
        this.M = cls;
        this.N = obj;
    }

    @Override // defpackage.k1
    public final void b() {
        gb6 gb6Var = this.L;
        if ((gb6Var != null) & (this.D instanceof t0)) {
            gb6Var.cancel(o());
        }
        this.L = null;
        this.M = null;
        this.N = null;
    }

    @Override // defpackage.k1
    public final String i() {
        String str;
        gb6 gb6Var = this.L;
        Class cls = this.M;
        Object obj = this.N;
        String strI = super.i();
        if (gb6Var != null) {
            str = "inputFuture=[" + gb6Var + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (strI != null) {
                return str.concat(strI);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    public Object p(Object obj, Throwable th) {
        ok0 ok0Var = (ok0) obj;
        gb6 gb6VarApply = ok0Var.apply(th);
        i6c.t(gb6VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", ok0Var);
        return gb6VarApply;
    }

    public void q(Object obj) {
        m((gb6) obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objX;
        gb6 gb6Var = this.L;
        Class cls = this.M;
        Object obj = this.N;
        if ((((gb6Var == null) | (cls == null)) || (obj == null)) || (this.D instanceof t0)) {
            return;
        }
        this.L = null;
        try {
            th = gb6Var instanceof k1 ? ((k1) gb6Var).n() : null;
            objX = th == null ? c6c.x(gb6Var) : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + gb6Var.getClass() + " threw " + e.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            k(objX);
            return;
        }
        if (!cls.isInstance(th)) {
            m(gb6Var);
            return;
        }
        try {
            Object objP = p(obj, th);
            this.M = null;
            this.N = null;
            q(objP);
        } catch (Throwable th2) {
            try {
                if (th2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                l(th2);
            } finally {
                this.M = null;
                this.N = null;
            }
        }
    }
}
