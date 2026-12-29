package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m2c extends k2c {
    public static final g2c d = new g2c((byte) 1);
    public static final yc e = new yc((byte) 10);
    public final AtomicInteger c = new AtomicInteger();

    @Override // defpackage.k2c
    public final void a() {
        this.c.decrementAndGet();
    }
}
