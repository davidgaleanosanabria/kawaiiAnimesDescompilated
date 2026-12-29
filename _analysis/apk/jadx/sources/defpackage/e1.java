package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1 extends j1 {
    @Override // defpackage.p1, java.util.concurrent.Future
    public final Object get() {
        return a();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.D instanceof s0;
    }

    @Override // defpackage.p1, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return b(j, timeUnit);
    }
}
