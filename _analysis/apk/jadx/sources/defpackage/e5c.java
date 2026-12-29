package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e5c {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public e5c(jn0 jn0Var) {
        this.e = jn0Var.D;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = jCurrentTimeMillis;
        this.b = jCurrentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
