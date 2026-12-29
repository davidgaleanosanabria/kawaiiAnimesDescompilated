package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a3 extends yk8 {
    @Override // defpackage.yk8
    public final int a(int i) {
        return (g().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.yk8
    public final float b() {
        return g().nextFloat();
    }

    @Override // defpackage.yk8
    public final int c() {
        return g().nextInt();
    }

    @Override // defpackage.yk8
    public final long d() {
        return g().nextLong();
    }

    public Random g() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        threadLocalRandomCurrent.getClass();
        return threadLocalRandomCurrent;
    }
}
