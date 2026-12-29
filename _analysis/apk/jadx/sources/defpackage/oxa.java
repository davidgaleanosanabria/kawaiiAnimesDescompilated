package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class oxa extends AtomicReference implements Runnable {
    public static final rl3 G;
    public static final rl3 H;
    public final /* synthetic */ byte D = 1;
    public final /* synthetic */ rxa E;
    public final Object F;

    static {
        byte b = 2;
        G = new rl3(b);
        H = new rl3(b);
    }

    public oxa(rxa rxaVar, Callable callable) {
        this.E = rxaVar;
        callable.getClass();
        this.F = callable;
    }

    public final void a(Object obj) {
        byte b = this.D;
        rxa rxaVar = this.E;
        switch (b) {
            case 0:
                rxaVar.m((gb6) obj);
                break;
            default:
                rxaVar.k(obj);
                break;
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        hc5 hc5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof hc5;
            rl3 rl3Var = H;
            if (!z2) {
                if (runnable != rl3Var) {
                    break;
                }
            } else {
                hc5Var = (hc5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == rl3Var || compareAndSet(runnable, rl3Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(hc5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsDone;
        Thread threadCurrentThread = Thread.currentThread();
        Object objCall = null;
        if (compareAndSet(null, threadCurrentThread)) {
            byte b = this.D;
            rxa rxaVar = this.E;
            switch (b) {
                case 0:
                    zIsDone = rxaVar.isDone();
                    break;
                default:
                    zIsDone = rxaVar.isDone();
                    break;
            }
            rl3 rl3Var = G;
            if (!zIsDone) {
                Object obj = this.F;
                try {
                    switch (b) {
                        case 0:
                            p69 p69Var = (p69) obj;
                            Callable callable = (Callable) p69Var.E;
                            u63 u63Var = u63.D;
                            rxa rxaVar2 = new rxa(callable);
                            u63Var.execute(rxaVar2);
                            i6c.t(rxaVar2, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", p69Var);
                            objCall = rxaVar2;
                            break;
                        default:
                            objCall = ((Callable) obj).call();
                            break;
                    }
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, rl3Var)) {
                            b(threadCurrentThread);
                        }
                        switch (b) {
                            case 0:
                                rxaVar.l(th);
                                return;
                            default:
                                rxaVar.l(th);
                                return;
                        }
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, rl3Var)) {
                            b(threadCurrentThread);
                        }
                        a(objCall);
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, rl3Var)) {
                b(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            a(objCall);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        String string;
        Runnable runnable = (Runnable) get();
        if (runnable == G) {
            str = "running=[DONE]";
        } else if (runnable instanceof hc5) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(", ");
        byte b = this.D;
        Object obj = this.F;
        switch (b) {
            case 0:
                string = ((p69) obj).toString();
                break;
            default:
                string = ((Callable) obj).toString();
                break;
        }
        sb.append(string);
        return sb.toString();
    }

    public oxa(rxa rxaVar, p69 p69Var) {
        this.E = rxaVar;
        this.F = p69Var;
    }
}
