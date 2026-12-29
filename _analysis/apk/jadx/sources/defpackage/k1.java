package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k1 implements gb6 {
    public static final boolean G;
    public static final l56 H;
    public static final ol I;
    public static final Object J;
    public volatile Object D;
    public volatile z0 E;
    public volatile i1 F;

    static {
        boolean z;
        Throwable th;
        ol c1Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        G = z;
        H = new l56(k1.class);
        Throwable th2 = null;
        try {
            c1Var = new h1();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                c1Var = new a1(AtomicReferenceFieldUpdater.newUpdater(i1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i1.class, i1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(k1.class, i1.class, "F"), AtomicReferenceFieldUpdater.newUpdater(k1.class, z0.class, "E"), AtomicReferenceFieldUpdater.newUpdater(k1.class, Object.class, "D"));
            } catch (Error | Exception e2) {
                th2 = e2;
                c1Var = new c1();
            }
        }
        I = c1Var;
        if (th2 != null) {
            l56 l56Var = H;
            Logger loggerB = l56Var.b();
            Level level = Level.SEVERE;
            loggerB.log(level, "UnsafeAtomicHelper is broken!", th);
            l56Var.b().log(level, "SafeAtomicHelper is broken!", th2);
        }
        J = new Object();
    }

    public static void d(k1 k1Var, boolean z) {
        z0 z0Var = null;
        while (true) {
            for (i1 i1VarB = I.B(k1Var); i1VarB != null; i1VarB = i1VarB.b) {
                Thread thread = i1VarB.a;
                if (thread != null) {
                    i1VarB.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            k1Var.b();
            z0 z0Var2 = z0Var;
            z0 z0VarA = I.A(k1Var);
            z0 z0Var3 = z0Var2;
            while (z0VarA != null) {
                z0 z0Var4 = z0VarA.c;
                z0VarA.c = z0Var3;
                z0Var3 = z0VarA;
                z0VarA = z0Var4;
            }
            while (z0Var3 != null) {
                z0Var = z0Var3.c;
                Runnable runnable = z0Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof b1) {
                    b1 b1Var = (b1) runnable;
                    k1Var = b1Var.D;
                    if (k1Var.D == b1Var) {
                        if (I.i(k1Var, b1Var, g(b1Var.E))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = z0Var3.b;
                    Objects.requireNonNull(executor);
                    e(runnable, executor);
                }
                z0Var3 = z0Var;
            }
            return;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            H.b().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof t0) {
            RuntimeException runtimeException = ((t0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof x0) {
            throw new ExecutionException(((x0) obj).a);
        }
        if (obj == J) {
            return null;
        }
        return obj;
    }

    public static Object g(gb6 gb6Var) {
        Object obj;
        Throwable thN;
        if (gb6Var instanceof d1) {
            Object t0Var = ((k1) gb6Var).D;
            if (t0Var instanceof t0) {
                t0 t0Var2 = (t0) t0Var;
                if (t0Var2.a) {
                    t0Var = t0Var2.b != null ? new t0(false, t0Var2.b) : t0.d;
                }
            }
            Objects.requireNonNull(t0Var);
            return t0Var;
        }
        if ((gb6Var instanceof k1) && (thN = ((k1) gb6Var).n()) != null) {
            return new x0(thN);
        }
        boolean zIsCancelled = gb6Var.isCancelled();
        boolean z = true;
        if ((!G) && zIsCancelled) {
            t0 t0Var3 = t0.d;
            Objects.requireNonNull(t0Var3);
            return t0Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = gb6Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error e) {
                e = e;
                return new x0(e);
            } catch (CancellationException e2) {
                if (zIsCancelled) {
                    return new t0(false, e2);
                }
                return new x0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + gb6Var, e2));
            } catch (ExecutionException e3) {
                if (!zIsCancelled) {
                    return new x0(e3.getCause());
                }
                return new t0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + gb6Var, e3));
            } catch (Exception e4) {
                e = e4;
                return new x0(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? J : obj;
        }
        return new t0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + gb6Var));
    }

    public final void a(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        c(sb, obj);
        sb.append("]");
    }

    @Override // defpackage.gb6
    public void addListener(Runnable runnable, Executor executor) {
        z0 z0Var;
        z0 z0Var2 = z0.d;
        i6c.v(executor, "Executor was null.");
        if (!isDone() && (z0Var = this.E) != z0Var2) {
            z0 z0Var3 = new z0(runnable, executor);
            do {
                z0Var3.c = z0Var;
                if (I.h(this, z0Var, z0Var3)) {
                    return;
                } else {
                    z0Var = this.E;
                }
            } while (z0Var != z0Var2);
        }
        e(runnable, executor);
    }

    public final void c(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append(s1.NULL);
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        t0 t0Var;
        Object obj = this.D;
        if (!(obj == null) && !(obj instanceof b1)) {
            return false;
        }
        if (G) {
            t0Var = new t0(z, new CancellationException("Future.cancel() was called."));
        } else {
            t0Var = z ? t0.c : t0.d;
            Objects.requireNonNull(t0Var);
        }
        boolean z2 = false;
        while (true) {
            if (I.i(this, obj, t0Var)) {
                d(this, z);
                if (obj instanceof b1) {
                    gb6 gb6Var = ((b1) obj).E;
                    if (gb6Var instanceof d1) {
                        this = (k1) gb6Var;
                        obj = this.D;
                        if ((obj == null) | (obj instanceof b1)) {
                            z2 = true;
                        }
                    } else {
                        gb6Var.cancel(z);
                    }
                }
                return true;
            }
            obj = this.D;
            if (!(obj instanceof b1)) {
                return z2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        i1 i1Var = i1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.D;
        if ((obj != null) && (!(obj instanceof b1))) {
            return f(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i1 i1Var2 = this.F;
            if (i1Var2 != i1Var) {
                i1 i1Var3 = new i1();
                z = true;
                while (true) {
                    ol olVar = I;
                    olVar.Y(i1Var3, i1Var2);
                    j2 = j3;
                    if (olVar.j(this, i1Var2, i1Var3)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                j(i1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.D;
                            if ((obj2 != null) && (!(obj2 instanceof b1))) {
                                return f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        j(i1Var3);
                        break;
                    }
                    i1Var2 = this.F;
                    if (i1Var2 != i1Var) {
                        j3 = j2;
                    }
                }
            }
            Object obj3 = this.D;
            Objects.requireNonNull(obj3);
            return f(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.D;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof b1))) {
                return f(obj4);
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
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == j2 || nanos2 > 1000) ? z : false;
            if (jConvert > j2) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z2) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z2) {
                strConcat = ll7.j(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(dl4.n(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.D instanceof t0;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.D;
        return (obj != null) & (!(obj instanceof b1));
    }

    public final void j(i1 i1Var) {
        i1Var.a = null;
        while (true) {
            i1 i1Var2 = this.F;
            if (i1Var2 != i1.c) {
                i1 i1Var3 = null;
                while (i1Var2 != null) {
                    i1 i1Var4 = i1Var2.b;
                    if (i1Var2.a != null) {
                        i1Var3 = i1Var2;
                    } else if (i1Var3 != null) {
                        i1Var3.b = i1Var4;
                        if (i1Var3.a == null) {
                        }
                    } else if (I.j(this, i1Var2, i1Var4)) {
                    }
                    i1Var2 = i1Var4;
                }
                return;
            }
            return;
        }
    }

    public final boolean k(Object obj) {
        if (obj == null) {
            obj = J;
        }
        if (!I.i(this, null, obj)) {
            return false;
        }
        d(this, false);
        return true;
    }

    public final boolean l(Throwable th) {
        th.getClass();
        if (!I.i(this, null, new x0(th))) {
            return false;
        }
        d(this, false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final boolean m(gb6 gb6Var) {
        x0 x0Var;
        gb6Var.getClass();
        Object obj = this.D;
        if (obj != null) {
            if (obj instanceof t0) {
                gb6Var.cancel(((t0) obj).a);
            }
        } else if (gb6Var.isDone()) {
            if (I.i(this, null, g(gb6Var))) {
                d(this, false);
                return true;
            }
        } else {
            b1 b1Var = new b1(this, gb6Var);
            if (I.i(this, null, b1Var)) {
                try {
                    gb6Var.addListener(b1Var, u63.D);
                    return true;
                } catch (Throwable th) {
                    try {
                        x0Var = new x0(th);
                    } catch (Error | Exception unused) {
                        x0Var = x0.b;
                    }
                    I.i(this, b1Var, x0Var);
                    return true;
                }
            }
            obj = this.D;
            if (obj instanceof t0) {
                gb6Var.cancel(((t0) obj).a);
            }
        }
        return false;
    }

    public final Throwable n() {
        if (!(this instanceof d1)) {
            return null;
        }
        Object obj = this.D;
        if (obj instanceof x0) {
            return ((x0) obj).a;
        }
        return null;
    }

    public final boolean o() {
        Object obj = this.D;
        return (obj instanceof t0) && ((t0) obj).a;
    }

    public String toString() {
        String strI;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.D;
            if (obj instanceof b1) {
                sb.append(", setFuture=[");
                gb6 gb6Var = ((b1) obj).E;
                try {
                    if (gb6Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(gb6Var);
                    }
                } catch (Exception | StackOverflowError e) {
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strI = i();
                    if (strI == null || strI.isEmpty()) {
                        strI = null;
                    }
                } catch (Exception | StackOverflowError e2) {
                    strI = "Exception thrown from implementation: " + e2.getClass();
                }
                if (strI != null) {
                    sb.append(", info=[");
                    sb.append(strI);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                a(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void b() {
    }

    public final void h() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        i1 i1Var = i1.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.D;
            if ((obj2 != null) & (!(obj2 instanceof b1))) {
                return f(obj2);
            }
            i1 i1Var2 = this.F;
            if (i1Var2 != i1Var) {
                i1 i1Var3 = new i1();
                do {
                    ol olVar = I;
                    olVar.Y(i1Var3, i1Var2);
                    if (olVar.j(this, i1Var2, i1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.D;
                            } else {
                                j(i1Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof b1))));
                        return f(obj);
                    }
                    i1Var2 = this.F;
                } while (i1Var2 != i1Var);
            }
            Object obj3 = this.D;
            Objects.requireNonNull(obj3);
            return f(obj3);
        }
        throw new InterruptedException();
    }
}
