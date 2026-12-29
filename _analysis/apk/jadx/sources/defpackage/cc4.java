package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class cc4 extends tna {
    public tna e;

    public cc4(tna tnaVar) {
        tnaVar.getClass();
        this.e = tnaVar;
    }

    @Override // defpackage.tna
    public final tna a() {
        return this.e.a();
    }

    @Override // defpackage.tna
    public final tna b() {
        return this.e.b();
    }

    @Override // defpackage.tna
    public final long c() {
        return this.e.c();
    }

    @Override // defpackage.tna
    public final tna d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.tna
    public final boolean e() {
        return this.e.e();
    }

    @Override // defpackage.tna
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.tna
    public final tna g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.e.g(j, timeUnit);
    }
}
