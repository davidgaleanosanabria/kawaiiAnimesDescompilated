package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uu1 {
    public final bk a;
    public final pj b;
    public long c;
    public wk4 d;
    public boolean e;
    public boolean f;
    public vu1 g = new vu1(2047, null);

    public uu1(bk bkVar, pj pjVar) {
        this.a = bkVar;
        this.b = pjVar;
    }

    public final void a(int i) {
        this.f = true;
        this.a.invoke(Boolean.FALSE, new vu1(2047, null));
        this.b.invoke(Integer.valueOf(i));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void b() {
        boolean z;
        boolean z2 = this.e;
        if (z2) {
            vu1 vu1Var = this.g;
            if (vu1Var.e || vu1Var.i) {
                this.f = true;
            }
        }
        if (z2) {
            vu1 vu1Var2 = this.g;
            z = (!vu1Var2.a || vu1Var2.e || this.f) ? false : true;
        }
        this.a.invoke(Boolean.valueOf(z), this.g);
    }

    public final void c() {
        boolean zIsTerminated;
        this.c++;
        AutoCloseable autoCloseable = this.d;
        if (autoCloseable != null) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    nb9.e();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        this.d = null;
        this.e = false;
        this.f = false;
        vu1 vu1Var = new vu1(2047, null);
        this.g = vu1Var;
        this.a.invoke(Boolean.FALSE, vu1Var);
    }
}
