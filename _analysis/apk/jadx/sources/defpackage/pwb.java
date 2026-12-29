package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class pwb {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = tj0.a;
        f = unsafe.objectFieldOffset(pwb.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(pwb.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(pwb.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(pwb.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(pwb.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(pwb.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final rda a(rda rdaVar) {
        if (b() == 127) {
            return rdaVar;
        }
        if (rdaVar.E) {
            c.incrementAndGet(this);
        }
        int intVolatile = tj0.a.getIntVolatile(this, g) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, rdaVar);
                b.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int b() {
        return tj0.a.getIntVolatile(this, g) - tj0.a.getIntVolatile(this, e);
    }

    public final rda c() {
        rda rdaVar;
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            pwb pwbVar = this;
            if (unsafe.compareAndSwapInt(pwbVar, j, intVolatile, intVolatile + 1) && (rdaVar = (rda) pwbVar.a.getAndSet(i, null)) != null) {
                if (rdaVar.E) {
                    c.decrementAndGet(pwbVar);
                }
                return rdaVar;
            }
            this = pwbVar;
        }
    }

    public final rda d(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        rda rdaVar = (rda) atomicReferenceArray.get(i2);
        if (rdaVar != null && rdaVar.E == z) {
            while (!atomicReferenceArray.compareAndSet(i2, rdaVar, null)) {
                if (atomicReferenceArray.get(i2) != rdaVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return rdaVar;
        }
        return null;
    }
}
