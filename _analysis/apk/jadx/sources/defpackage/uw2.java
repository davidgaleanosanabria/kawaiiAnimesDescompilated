package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uw2 implements uf7 {
    public static final /* synthetic */ long H = tj0.a.objectFieldOffset(uw2.class.getDeclaredField("top"));
    public final int D;
    public final int E;
    public final AtomicReferenceArray F;
    public final int[] G;
    private volatile /* synthetic */ long top;

    public uw2(int i) {
        if (i <= 0) {
            nb9.g(dl4.g(i, "capacity should be positive but it is "));
            throw null;
        }
        if (i > 536870911) {
            nb9.g(dl4.g(i, "capacity should be less or equal to 536870911 but it is "));
            throw null;
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i << 2) - 1) << 1;
        this.D = iHighestOneBit;
        this.E = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i2 = iHighestOneBit + 1;
        this.F = new AtomicReferenceArray(i2);
        this.G = new int[i2];
    }

    @Override // defpackage.uf7
    public final void O(Object obj) {
        uw2 uw2Var;
        obj.getClass();
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.E) + 1;
        int i = 0;
        while (i < 8) {
            AtomicReferenceArray atomicReferenceArray = this.F;
            while (true) {
                if (!atomicReferenceArray.compareAndSet(iIdentityHashCode, null, obj)) {
                    uw2Var = this;
                    if (atomicReferenceArray.get(iIdentityHashCode) != null) {
                        break;
                    } else {
                        this = uw2Var;
                    }
                } else {
                    if (iIdentityHashCode <= 0) {
                        fi3.j("index should be positive");
                        return;
                    }
                    while (true) {
                        long j = this.top;
                        long j2 = ((((j >> 32) & 4294967295L) + 1) << 32) | ((long) iIdentityHashCode);
                        this.G[iIdentityHashCode] = (int) (4294967295L & j);
                        uw2 uw2Var2 = this;
                        if (tj0.a.compareAndSwapLong(uw2Var2, H, j, j2)) {
                            return;
                        } else {
                            this = uw2Var2;
                        }
                    }
                }
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = uw2Var.D;
            }
            i++;
            this = uw2Var;
        }
    }

    @Override // defpackage.uf7
    public final void a() {
        while (e() != null) {
        }
    }

    public Object d() {
        return new byte[4096];
    }

    public final Object e() {
        int i;
        uw2 uw2Var;
        while (true) {
            long j = this.top;
            if (j != 0) {
                long j2 = ((j >> 32) & 4294967295L) + 1;
                i = (int) (4294967295L & j);
                if (i != 0) {
                    uw2Var = this;
                    if (tj0.a.compareAndSwapLong(uw2Var, H, j, (j2 << 32) | ((long) this.G[i]))) {
                        break;
                    }
                    this = uw2Var;
                }
            }
            i = 0;
            uw2Var = this;
            break;
        }
        if (i == 0) {
            return null;
        }
        return uw2Var.F.getAndSet(i, null);
    }

    public final void i(Object obj) {
        obj.getClass();
    }

    @Override // defpackage.uf7
    public final Object o() {
        Object objE = e();
        return objE != null ? b(objE) : d();
    }

    public Object b(Object obj) {
        return obj;
    }
}
