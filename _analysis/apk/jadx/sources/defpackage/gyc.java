package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gyc extends kyc {
    public static Object b(Object obj) throws ExecutionException {
        if (obj instanceof dyc) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((dyc) obj).b);
            throw cancellationException;
        }
        if (obj instanceof eyc) {
            throw new ExecutionException(((eyc) obj).a);
        }
        if (obj == kyc.G) {
            return null;
        }
        return obj;
    }

    public static Object e(gyc gycVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = gycVar.get();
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

    public static void f(gyc gycVar) {
        gycVar.getClass();
        for (jyc jycVarY = kyc.J.Y(gycVar); jycVarY != null; jycVarY = jycVarY.b) {
            Thread thread = jycVarY.a;
            if (thread != null) {
                jycVarY.a = null;
                LockSupport.unpark(thread);
            }
        }
        gycVar.c();
        fyc fycVarZ = kyc.J.Z(gycVar);
        fyc fycVar = null;
        while (fycVarZ != null) {
            fyc fycVar2 = fycVarZ.c;
            fycVarZ.c = fycVar;
            fycVar = fycVarZ;
            fycVarZ = fycVar2;
        }
        while (fycVar != null) {
            Runnable runnable = fycVar.a;
            fyc fycVar3 = fycVar.c;
            Objects.requireNonNull(runnable);
            Executor executor = fycVar.b;
            Objects.requireNonNull(executor);
            h(runnable, executor);
            fycVar = fycVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        Logger logger;
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            l56 l56Var = kyc.H;
            Logger logger2 = (Logger) l56Var.G;
            if (logger2 != null) {
                logger = logger2;
            } else {
                synchronized (((yh1) l56Var.F)) {
                    Logger logger3 = (Logger) l56Var.G;
                    if (logger3 != null) {
                        logger = logger3;
                    } else {
                        l56Var.G = Logger.getLogger((String) l56Var.E);
                        logger = (Logger) l56Var.G;
                    }
                }
            }
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", rz1.p(new StringBuilder(strValueOf.length() + 57 + strValueOf2.length()), "RuntimeException while executing runnable ", strValueOf, " with executor ", strValueOf2), (Throwable) e);
        }
    }

    @Override // defpackage.gb6
    public final void addListener(Runnable runnable, Executor executor) {
        fyc fycVar;
        fyc fycVar2 = fyc.d;
        if (executor == null) {
            l24.r("Executor was null.");
            return;
        }
        if (!isDone() && (fycVar = this.E) != fycVar2) {
            fyc fycVar3 = new fyc(runnable, executor);
            do {
                fycVar3.c = fycVar;
                if (kyc.J.X(this, fycVar, fycVar3)) {
                    return;
                } else {
                    fycVar = this.E;
                }
            } while (fycVar != fycVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        dyc dycVar;
        Object obj = this.D;
        if (obj != null) {
            return false;
        }
        if (kyc.I) {
            dycVar = new dyc(z, new CancellationException("Future.cancel() was called."));
        } else {
            dycVar = z ? dyc.c : dyc.d;
            Objects.requireNonNull(dycVar);
        }
        if (!kyc.J.a0(this, obj, dycVar)) {
            return false;
        }
        f(this);
        return true;
    }

    public abstract String d();

    public final void g(StringBuilder sb) {
        try {
            Object objE = e(this);
            sb.append("SUCCESS, result=[");
            if (objE == null) {
                sb.append(s1.NULL);
            } else if (objE == this) {
                sb.append("this future");
            } else {
                sb.append(objE.getClass().getName());
                sb.append('@');
                sb.append(Integer.toHexString(System.identityHashCode(objE)));
            }
            sb.append(s1.END_LIST);
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append(s1.END_LIST);
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        jyc jycVar = jyc.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.D;
        if (obj != null) {
            return b(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            jyc jycVar2 = this.F;
            if (jycVar2 != jycVar) {
                jyc jycVar3 = new jyc();
                while (true) {
                    z3c z3cVar = kyc.J;
                    z3cVar.V(jycVar3, jycVar2);
                    boolean zW = z3cVar.W(this, jycVar2, jycVar3);
                    j2 = j3;
                    if (zW) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(jycVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.D;
                            if (obj2 != null) {
                                return b(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        a(jycVar3);
                        break;
                    }
                    jycVar2 = this.F;
                    if (jycVar2 != jycVar) {
                        j3 = j2;
                    }
                }
            }
            Object obj3 = this.D;
            Objects.requireNonNull(obj3);
            return b(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.D;
            if (obj4 != null) {
                return b(obj4);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 8 + String.valueOf(lowerCase2).length());
        sb.append("Waited ");
        sb.append(j);
        sb.append(' ');
        sb.append(lowerCase2);
        String string3 = sb.toString();
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(jConvert).length() + strConcat.length() + 1 + String.valueOf(lowerCase).length());
                sb2.append(strConcat);
                sb2.append(jConvert);
                sb2.append(' ');
                sb2.append(lowerCase);
                String string4 = sb2.toString();
                if (z) {
                    string4 = string4.concat(",");
                }
                strConcat = string4.concat(" ");
            }
            if (z) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(nanos2).length() + strConcat.length() + 13);
                sb3.append(strConcat);
                sb3.append(nanos2);
                sb3.append(" nanoseconds ");
                strConcat = sb3.toString();
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ll7.q(new StringBuilder(string3.length() + 5 + string.length()), string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.D instanceof dyc;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.D != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.D instanceof dyc) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            g(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                strConcat = d();
                if (strConcat == null || strConcat.isEmpty()) {
                    strConcat = null;
                }
            } catch (Throwable th) {
                if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                    throw th;
                }
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th.getClass()));
            }
            if (strConcat != null) {
                sb.append(", info=[");
                sb.append(strConcat);
                sb.append(s1.END_LIST);
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                g(sb);
            }
        }
        sb.append(s1.END_LIST);
        return sb.toString();
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        jyc jycVar = jyc.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.D;
            if (obj2 != null) {
                return b(obj2);
            }
            jyc jycVar2 = this.F;
            if (jycVar2 != jycVar) {
                jyc jycVar3 = new jyc();
                do {
                    z3c z3cVar = kyc.J;
                    z3cVar.V(jycVar3, jycVar2);
                    if (z3cVar.W(this, jycVar2, jycVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.D;
                            } else {
                                a(jycVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return b(obj);
                    }
                    jycVar2 = this.F;
                } while (jycVar2 != jycVar);
            }
            Object obj3 = this.D;
            Objects.requireNonNull(obj3);
            return b(obj3);
        }
        throw new InterruptedException();
    }
}
