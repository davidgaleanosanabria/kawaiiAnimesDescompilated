package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yb4 extends k84 {
    public final gb6 L;

    public yb4(gb6 gb6Var) {
        this.L = gb6Var;
    }

    @Override // defpackage.k1, defpackage.gb6
    public final void addListener(Runnable runnable, Executor executor) {
        this.L.addListener(runnable, executor);
    }

    @Override // defpackage.k1, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.L.cancel(z);
    }

    @Override // defpackage.k1, java.util.concurrent.Future
    public final Object get() {
        return this.L.get();
    }

    @Override // defpackage.k1, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.L.isCancelled();
    }

    @Override // defpackage.k1, java.util.concurrent.Future
    public final boolean isDone() {
        return this.L.isDone();
    }

    @Override // defpackage.k1
    public final String toString() {
        return this.L.toString();
    }

    @Override // defpackage.k1, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.L.get(j, timeUnit);
    }
}
