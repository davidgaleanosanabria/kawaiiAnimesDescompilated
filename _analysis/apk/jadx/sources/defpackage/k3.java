package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k3 implements gb6 {
    public static final boolean G = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger H = Logger.getLogger(k3.class.getName());
    public static final m61 I;
    public static final Object J;
    public volatile Object D;
    public volatile g3 E;
    public volatile j3 F;

    static {
        m61 i3Var;
        try {
            i3Var = new h3(AtomicReferenceFieldUpdater.newUpdater(j3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(j3.class, j3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(k3.class, j3.class, "F"), AtomicReferenceFieldUpdater.newUpdater(k3.class, g3.class, "E"), AtomicReferenceFieldUpdater.newUpdater(k3.class, Object.class, "D"));
            th = null;
        } catch (Throwable th) {
            th = th;
            i3Var = new i3();
        }
        I = i3Var;
        if (th != null) {
            H.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        J = new Object();
    }

    public static void c(k3 k3Var) {
        j3 j3Var;
        g3 g3Var;
        g3 g3Var2;
        g3 g3Var3;
        do {
            j3Var = k3Var.F;
        } while (!I.g(k3Var, j3Var, j3.c));
        while (true) {
            g3Var = null;
            if (j3Var == null) {
                break;
            }
            Thread thread = j3Var.a;
            if (thread != null) {
                j3Var.a = null;
                LockSupport.unpark(thread);
            }
            j3Var = j3Var.b;
        }
        k3Var.b();
        do {
            g3Var2 = k3Var.E;
        } while (!I.e(k3Var, g3Var2, g3.d));
        while (true) {
            g3Var3 = g3Var;
            g3Var = g3Var2;
            if (g3Var == null) {
                break;
            }
            g3Var2 = g3Var.c;
            g3Var.c = g3Var3;
        }
        while (g3Var3 != null) {
            g3 g3Var4 = g3Var3.c;
            d(g3Var3.a, g3Var3.b);
            g3Var3 = g3Var4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            H.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof e3) {
            CancellationException cancellationException = ((e3) obj).b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof f3) {
            throw new ExecutionException(((f3) obj).a);
        }
        if (obj == J) {
            return null;
        }
        return obj;
    }

    public static Object f(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            sb.append(objF == this ? "this future" : String.valueOf(objF));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // defpackage.gb6
    public final void addListener(Runnable runnable, Executor executor) {
        executor.getClass();
        g3 g3Var = this.E;
        g3 g3Var2 = g3.d;
        if (g3Var != g3Var2) {
            g3 g3Var3 = new g3(runnable, executor);
            do {
                g3Var3.c = g3Var;
                if (I.e(this, g3Var, g3Var3)) {
                    return;
                } else {
                    g3Var = this.E;
                }
            } while (g3Var != g3Var2);
        }
        d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        e3 e3Var;
        Object obj = this.D;
        if (obj != null) {
            return false;
        }
        if (G) {
            e3Var = new e3(z, new CancellationException("Future.cancel() was called."));
        } else {
            e3Var = z ? e3.c : e3.d;
        }
        if (!I.f(this, obj, e3Var)) {
            return false;
        }
        c(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        j3 j3Var = j3.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.D;
        if (obj != null) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            j3 j3Var2 = this.F;
            if (j3Var2 != j3Var) {
                j3 j3Var3 = new j3();
                while (true) {
                    m61 m61Var = I;
                    m61Var.C(j3Var3, j3Var2);
                    if (m61Var.g(this, j3Var2, j3Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(j3Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.D;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(j3Var3);
                        break;
                    }
                    j3Var2 = this.F;
                    if (j3Var2 == j3Var) {
                    }
                }
            }
            return e(this.D);
        }
        while (nanos > 0) {
            Object obj3 = this.D;
            if (obj3 != null) {
                return e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbR = ll7.r(j, "Waited ", " ");
        sbR.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbR.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z) {
                strConcat = ll7.j(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(dl4.n(string3, " for ", string));
    }

    public final void h(j3 j3Var) {
        j3Var.a = null;
        while (true) {
            j3 j3Var2 = this.F;
            if (j3Var2 != j3.c) {
                j3 j3Var3 = null;
                while (j3Var2 != null) {
                    j3 j3Var4 = j3Var2.b;
                    if (j3Var2.a != null) {
                        j3Var3 = j3Var2;
                    } else if (j3Var3 != null) {
                        j3Var3.b = j3Var4;
                        if (j3Var3.a == null) {
                        }
                    } else if (I.g(this, j3Var2, j3Var4)) {
                    }
                    j3Var2 = j3Var4;
                }
                return;
            }
            return;
        }
    }

    public final boolean i(Object obj) {
        if (obj == null) {
            obj = J;
        }
        if (!I.f(this, null, obj)) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.D instanceof e3;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.D != null;
    }

    public boolean j(Throwable th) {
        if (!I.f(this, null, new f3(th))) {
            return false;
        }
        c(this);
        return true;
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.D instanceof e3) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e) {
                strG = "Exception thrown from implementation: " + e.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strG);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        j3 j3Var = j3.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.D;
            if (obj2 != null) {
                return e(obj2);
            }
            j3 j3Var2 = this.F;
            if (j3Var2 != j3Var) {
                j3 j3Var3 = new j3();
                do {
                    m61 m61Var = I;
                    m61Var.C(j3Var3, j3Var2);
                    if (m61Var.g(this, j3Var2, j3Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.D;
                            } else {
                                h(j3Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    j3Var2 = this.F;
                } while (j3Var2 != j3Var);
            }
            return e(this.D);
        }
        throw new InterruptedException();
    }
}
