package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pxa extends AtomicReference implements Runnable {
    public static final rl3 G;
    public static final rl3 H;
    public static final rl3 I;
    public static final rl3 J;
    public final /* synthetic */ byte D = 0;
    public final Callable E;
    public final /* synthetic */ RunnableFuture F;

    static {
        byte b = 1;
        G = new rl3(b);
        H = new rl3(b);
        byte b2 = 8;
        I = new rl3(b2);
        J = new rl3(b2);
    }

    public pxa(uyc uycVar, Callable callable) {
        this.F = uycVar;
        callable.getClass();
        this.E = callable;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        gc5 gc5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof gc5;
            rl3 rl3Var = H;
            if (!z2) {
                if (runnable != rl3Var) {
                    break;
                }
            } else {
                gc5Var = (gc5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable != rl3Var) {
                while (true) {
                    if (compareAndSet(runnable, rl3Var)) {
                        if (!Thread.interrupted() || z) {
                            z = true;
                        } else {
                            z = false;
                        }
                        LockSupport.park(gc5Var);
                    } else if (get() != runnable) {
                    }
                }
            } else {
                if (Thread.interrupted()) {
                    z = true;
                } else {
                    z = true;
                }
                LockSupport.park(gc5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        lyc lycVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof lyc;
            rl3 rl3Var = J;
            if (!z2) {
                if (runnable != rl3Var) {
                    break;
                }
            } else {
                lycVar = (lyc) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == rl3Var || compareAndSet(runnable, rl3Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(lycVar);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c7 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e7 A[FINALLY_INSNS] */
    /* JADX WARN: Code duplicated, block: B:78:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x0109  */
    /* JADX WARN: Code duplicated, block: B:85:0x0113 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Runnable
    public final void run() throws Exception {
        boolean zE;
        Object objCall;
        Object objCall2;
        byte b = this.D;
        Callable callable = this.E;
        RunnableFuture runnableFuture = this.F;
        switch (b) {
            case 0:
                qxa qxaVar = (qxa) runnableFuture;
                Thread threadCurrentThread = Thread.currentThread();
                while (!compareAndSet(null, threadCurrentThread)) {
                    if (get() != null) {
                        return;
                    }
                }
                boolean zIsDone = qxaVar.isDone();
                rl3 rl3Var = G;
                if (zIsDone) {
                    objCall = null;
                } else {
                    try {
                        objCall = callable.call();
                    } catch (Throwable th) {
                        try {
                            if (th instanceof InterruptedException) {
                                Thread.currentThread().interrupt();
                                break;
                            }
                            while (!zCompareAndSet) {
                                if (get() != threadCurrentThread) {
                                    if (zIsDone) {
                                        return;
                                    }
                                    zE = p1.I.e(qxaVar, null, new w0(th));
                                    if (zE) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                break;
                            }
                            if (zIsDone) {
                                zE = p1.I.e(qxaVar, null, new w0(th));
                                if (zE) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        } finally {
                            while (!compareAndSet(threadCurrentThread, rl3Var)) {
                                if (get() != threadCurrentThread) {
                                    a(threadCurrentThread);
                                    if (!zIsDone) {
                                        if (p1.I.e(qxaVar, null, p1.G)) {
                                            j1.g(qxaVar);
                                        }
                                    }
                                }
                            }
                            if (!zIsDone) {
                                if (p1.I.e(qxaVar, null, p1.G)) {
                                    j1.g(qxaVar);
                                }
                            }
                        }
                    }
                }
                while (!compareAndSet(threadCurrentThread, rl3Var)) {
                    if (get() != threadCurrentThread) {
                        a(threadCurrentThread);
                        if (zIsDone) {
                            return;
                        }
                        if (objCall == null) {
                            objCall = p1.G;
                        }
                        if (p1.I.e(qxaVar, null, objCall)) {
                            j1.g(qxaVar);
                            return;
                        }
                        return;
                    }
                }
                if (zIsDone) {
                    if (objCall == null) {
                        objCall = p1.G;
                    }
                    if (p1.I.e(qxaVar, null, objCall)) {
                        j1.g(qxaVar);
                        return;
                    }
                    return;
                }
                return;
            default:
                uyc uycVar = (uyc) runnableFuture;
                Thread threadCurrentThread2 = Thread.currentThread();
                if (compareAndSet(null, threadCurrentThread2)) {
                    boolean zIsDone2 = uycVar.isDone();
                    rl3 rl3Var2 = I;
                    if (!zIsDone2) {
                        try {
                            objCall2 = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(threadCurrentThread2, rl3Var2)) {
                                    b(threadCurrentThread2);
                                }
                                boolean zA0 = kyc.J.a0(uycVar, null, new eyc(th2));
                                if (zA0) {
                                    return;
                                } else {
                                    return;
                                }
                            } finally {
                                if (!compareAndSet(threadCurrentThread2, rl3Var2)) {
                                    b(threadCurrentThread2);
                                }
                                uycVar.getClass();
                                if (kyc.J.a0(uycVar, null, kyc.G)) {
                                    gyc.f(uycVar);
                                }
                            }
                        }
                        break;
                    } else {
                        objCall2 = null;
                    }
                    if (!compareAndSet(threadCurrentThread2, rl3Var2)) {
                        b(threadCurrentThread2);
                    }
                    if (zIsDone2) {
                        return;
                    }
                    uycVar.getClass();
                    if (objCall2 == null) {
                        objCall2 = kyc.G;
                    }
                    if (kyc.J.a0(uycVar, null, objCall2)) {
                        gyc.f(uycVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        byte b = this.D;
        Callable callable = this.E;
        String string = "running=[NOT STARTED YET]";
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) get();
                if (runnable == G) {
                    string = "running=[DONE]";
                } else if (runnable instanceof gc5) {
                    string = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    string = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                return string + ", " + callable.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == I) {
                    string = "running=[DONE]";
                } else if (runnable2 instanceof lyc) {
                    string = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    String name = ((Thread) runnable2).getName();
                    StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 21);
                    sb.append("running=[RUNNING ON ");
                    sb.append(name);
                    sb.append(s1.END_LIST);
                    string = sb.toString();
                }
                String string2 = callable.toString();
                return ll7.q(new StringBuilder(string.length() + 2 + String.valueOf(string2).length()), string, ", ", string2);
        }
    }

    public pxa(qxa qxaVar, Callable callable) {
        this.F = qxaVar;
        callable.getClass();
        this.E = callable;
    }
}
