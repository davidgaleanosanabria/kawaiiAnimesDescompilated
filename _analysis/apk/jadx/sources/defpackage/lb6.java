package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lb6 extends FutureTask implements fb6 {
    public final st3 D;

    public lb6(Callable callable) {
        super(callable);
        this.D = new st3();
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        st3 st3Var = this.D;
        synchronized (st3Var.b) {
            if (st3Var.c) {
                return;
            }
            st3Var.c = true;
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        return nanos <= 2147483647999999999L ? super.get(j, timeUnit) : super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
