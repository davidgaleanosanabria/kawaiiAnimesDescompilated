package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hi1 implements gb6 {
    public final WeakReference D;
    public final gi1 E = new gi1(this);

    public hi1(fi1 fi1Var) {
        this.D = new WeakReference(fi1Var);
    }

    public final boolean a(Throwable th) {
        return this.E.j(th);
    }

    @Override // defpackage.gb6
    public final void addListener(Runnable runnable, Executor executor) {
        this.E.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        fi1 fi1Var = (fi1) this.D.get();
        boolean zCancel = this.E.cancel(z);
        if (zCancel && fi1Var != null) {
            fi1Var.a = null;
            fi1Var.b = null;
            fi1Var.c.i(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.E.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.E.D instanceof e3;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.E.isDone();
    }

    public final String toString() {
        return this.E.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.E.get(j, timeUnit);
    }
}
