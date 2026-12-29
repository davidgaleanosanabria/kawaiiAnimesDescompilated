package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v19 implements RunnableFuture {
    public final uf2 D = new uf2(0);
    public final uf2 E = new uf2(0);
    public final Object F = new Object();
    public Exception G;
    public Object H;
    public Thread I;
    public boolean J;

    public final void a() {
        this.E.c();
    }

    public abstract Object c();

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean z2;
        synchronized (this.F) {
            if (!this.J) {
                uf2 uf2Var = this.E;
                synchronized (uf2Var) {
                    try {
                        z2 = uf2Var.b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z2) {
                    this.J = true;
                    b();
                    Thread thread = this.I;
                    if (thread == null) {
                        this.D.f();
                        this.E.f();
                    } else if (z) {
                        thread.interrupt();
                    }
                    return true;
                }
            }
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (!this.E.b(TimeUnit.MILLISECONDS.convert(j, timeUnit))) {
            throw new TimeoutException();
        }
        if (this.J) {
            throw new CancellationException();
        }
        Exception exc = this.G;
        if (exc == null) {
            return this.H;
        }
        throw new ExecutionException(exc);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.J;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        boolean z;
        uf2 uf2Var = this.E;
        synchronized (uf2Var) {
            z = uf2Var.b;
        }
        return z;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.F) {
            if (this.J) {
                return;
            }
            this.I = Thread.currentThread();
            this.D.f();
            try {
                try {
                    this.H = c();
                    synchronized (this.F) {
                        this.E.f();
                        this.I = null;
                        Thread.interrupted();
                    }
                } catch (Exception e) {
                    this.G = e;
                    synchronized (this.F) {
                        this.E.f();
                        this.I = null;
                        Thread.interrupted();
                    }
                }
            } catch (Throwable th) {
                synchronized (this.F) {
                    this.E.f();
                    this.I = null;
                    Thread.interrupted();
                    throw th;
                }
            }
        }
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException {
        this.E.a();
        if (!this.J) {
            Exception exc = this.G;
            if (exc == null) {
                return this.H;
            }
            throw new ExecutionException(exc);
        }
        throw new CancellationException();
    }
}
