package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uyc extends gyc implements RunnableFuture {
    public volatile pxa K;

    public uyc(Callable callable) {
        this.K = new pxa(this, callable);
    }

    @Override // defpackage.gyc
    public final void c() {
        pxa pxaVar;
        Object obj = this.D;
        if ((obj instanceof dyc) && ((dyc) obj).a && (pxaVar = this.K) != null) {
            rl3 rl3Var = pxa.J;
            rl3 rl3Var2 = pxa.I;
            Runnable runnable = (Runnable) pxaVar.get();
            if (runnable instanceof Thread) {
                lyc lycVar = new lyc(pxaVar);
                lycVar.a(Thread.currentThread());
                if (pxaVar.compareAndSet(runnable, lycVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) pxaVar.getAndSet(rl3Var2)) == rl3Var) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) pxaVar.getAndSet(rl3Var2)) == rl3Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.K = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gyc
    public final String d() {
        pxa pxaVar = this.K;
        if (pxaVar != null) {
            String string = pxaVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 7);
            sb.append("task=[");
            sb.append(string);
            sb.append(s1.END_LIST);
            return sb.toString();
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(String.valueOf(delay).length() + 21);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() throws Exception {
        pxa pxaVar = this.K;
        if (pxaVar != null) {
            pxaVar.run();
        }
        this.K = null;
    }
}
