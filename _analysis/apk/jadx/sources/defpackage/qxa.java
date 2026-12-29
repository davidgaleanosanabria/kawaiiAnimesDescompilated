package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qxa extends j1 implements RunnableFuture {
    public volatile pxa J;

    public qxa(Callable callable) {
        this.J = new pxa(this, callable);
    }

    @Override // defpackage.j1
    public final void e() {
        pxa pxaVar;
        Object obj = this.D;
        if ((obj instanceof s0) && ((s0) obj).a && (pxaVar = this.J) != null) {
            Runnable runnable = (Runnable) pxaVar.get();
            if (runnable instanceof Thread) {
                gc5 gc5Var = new gc5(pxaVar);
                gc5.a(gc5Var, Thread.currentThread());
                while (!pxaVar.compareAndSet(runnable, gc5Var)) {
                    if (pxaVar.get() != runnable) {
                    }
                }
                try {
                    ((Thread) runnable).interrupt();
                    if (((Runnable) pxaVar.getAndSet(pxa.G)) == pxa.H) {
                        LockSupport.unpark((Thread) runnable);
                    }
                } catch (Throwable th) {
                    if (((Runnable) pxaVar.getAndSet(pxa.G)) == pxa.H) {
                        LockSupport.unpark((Thread) runnable);
                    }
                    throw th;
                }
            }
        }
        this.J = null;
    }

    @Override // defpackage.p1, java.util.concurrent.Future
    public final Object get() {
        return a();
    }

    @Override // defpackage.j1
    public final String i() {
        pxa pxaVar = this.J;
        if (pxaVar == null) {
            return super.i();
        }
        return "task=[" + pxaVar + "]";
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.D instanceof s0;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() throws Exception {
        pxa pxaVar = this.J;
        if (pxaVar != null) {
            pxaVar.run();
        }
        this.J = null;
    }

    @Override // defpackage.p1, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return b(j, timeUnit);
    }
}
