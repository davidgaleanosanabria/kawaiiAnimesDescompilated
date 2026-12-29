package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a4 extends j84 implements Runnable {
    public static final /* synthetic */ int N = 0;
    public gb6 L;
    public Object M;

    public a4(gb6 gb6Var, Object obj) {
        gb6Var.getClass();
        this.L = gb6Var;
        this.M = obj;
    }

    public static y3 p(gb6 gb6Var, ok0 ok0Var, Executor executor) {
        executor.getClass();
        y3 y3Var = new y3(gb6Var, ok0Var);
        gb6Var.addListener(y3Var, ck1.W(executor, y3Var));
        return y3Var;
    }

    @Override // defpackage.k1
    public final void b() {
        gb6 gb6Var = this.L;
        if ((gb6Var != null) & (this.D instanceof t0)) {
            gb6Var.cancel(o());
        }
        this.L = null;
        this.M = null;
    }

    @Override // defpackage.k1
    public final String i() {
        String str;
        gb6 gb6Var = this.L;
        Object obj = this.M;
        String strI = super.i();
        if (gb6Var != null) {
            str = "inputFuture=[" + gb6Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (strI != null) {
                return str.concat(strI);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    public Object q(Object obj, Object obj2) {
        ok0 ok0Var = (ok0) obj;
        gb6 gb6VarApply = ok0Var.apply(obj2);
        i6c.t(gb6VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", ok0Var);
        return gb6VarApply;
    }

    public void r(Object obj) {
        m((gb6) obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        gb6 gb6Var = this.L;
        Object obj = this.M;
        if (((this.D instanceof t0) | (gb6Var == null)) || (obj == null)) {
            return;
        }
        this.L = null;
        if (gb6Var.isCancelled()) {
            m(gb6Var);
            return;
        }
        try {
            try {
                Object objQ = q(obj, c6c.x(gb6Var));
                this.M = null;
                r(objQ);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    l(th);
                } finally {
                    this.M = null;
                }
            }
        } catch (Error e) {
            l(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            l(e2.getCause());
        } catch (Exception e3) {
            l(e3);
        }
    }
}
