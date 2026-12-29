package defpackage;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j1 extends p1 {
    public static void g(j1 j1Var) {
        for (o1 o1VarW = p1.I.w(j1Var); o1VarW != null; o1VarW = o1VarW.b) {
            Thread thread = o1VarW.a;
            if (thread != null) {
                o1VarW.a = null;
                LockSupport.unpark(thread);
            }
        }
        j1Var.e();
        y0 y0VarV = p1.I.v(j1Var);
        y0 y0Var = null;
        while (y0VarV != null) {
            y0 y0Var2 = y0VarV.a;
            y0VarV.a = y0Var;
            y0Var = y0VarV;
            y0VarV = y0Var2;
        }
        if (y0Var != null) {
            throw null;
        }
    }

    public static Object h(Object obj) throws ExecutionException {
        if (obj instanceof s0) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((s0) obj).b);
            throw cancellationException;
        }
        if (obj instanceof w0) {
            throw new ExecutionException(((w0) obj).a);
        }
        if (obj == p1.G) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        s0 s0Var;
        Object obj = this.D;
        if (obj != null) {
            return false;
        }
        if (p1.H) {
            s0Var = new s0(z, new CancellationException("Future.cancel() was called."));
        } else {
            s0Var = z ? s0.c : s0.d;
            Objects.requireNonNull(s0Var);
        }
        if (!p1.I.e(this, obj, s0Var)) {
            return false;
        }
        g(this);
        return true;
    }

    public final void d(StringBuilder sb) {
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
        f(sb, obj);
        sb.append("]");
    }

    public final void f(StringBuilder sb, Object obj) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.D != null;
    }

    public final String toString() {
        String strI;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.uploader.shaded.guava.util.concurrent.")) {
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
            d(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                strI = i();
                if (strI == null || strI.isEmpty()) {
                    strI = null;
                }
            } catch (Throwable th) {
                if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                    throw th;
                }
                strI = "Exception thrown from implementation: " + th.getClass();
            }
            if (strI != null) {
                sb.append(", info=[");
                sb.append(strI);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                d(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void e() {
    }
}
