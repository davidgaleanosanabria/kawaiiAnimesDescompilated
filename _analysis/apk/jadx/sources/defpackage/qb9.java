package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qb9 extends sf2 implements cd7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater H = AtomicIntegerFieldUpdater.newUpdater(qb9.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long I = tj0.a.objectFieldOffset(qb9.class.getDeclaredField("cleanedAndPointers$volatile"));
    public final long G;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public qb9(long j, qb9 qb9Var, int i) {
        super(qb9Var);
        this.G = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.sf2
    public final boolean d() {
        return tj0.a.getIntVolatile(this, I) == g() && c() != null;
    }

    public final boolean f() {
        return H.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, xk2 xk2Var);

    public final void i() {
        if (H.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = I;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            qb9 qb9Var = this;
            if (unsafe.compareAndSwapInt(qb9Var, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = qb9Var;
        }
    }
}
