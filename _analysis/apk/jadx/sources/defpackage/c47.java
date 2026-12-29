package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class c47 extends ke9 implements x37 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater L = AtomicReferenceFieldUpdater.newUpdater(c47.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long M = tj0.a.objectFieldOffset(c47.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public c47() {
        super(1);
        this.owner$volatile = ol.d;
        new r70(this, (byte) 8);
    }

    @Override // defpackage.x37
    public final dc9 getOnLock() {
        t6b.g(3, a47.D);
        t6b.g(3, b47.D);
        return new no4((byte) 16);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001e A[RETURN] */
    @Override // defpackage.x37
    public final boolean holdsLock(Object obj) {
        char c;
        while (isLocked()) {
            Object objectVolatile = tj0.a.getObjectVolatile(this, M);
            if (objectVolatile != ol.d) {
                c = objectVolatile == obj ? (char) 1 : (char) 2;
                if (c == 1) {
                    return true;
                }
                return false;
            }
        }
        c = 0;
        if (c == 1) {
            return true;
        }
        return false;
    }

    @Override // defpackage.x37
    public final boolean isLocked() {
        return Math.max(tj0.a.getIntVolatile(this, ke9.I), 0) == 0;
    }

    @Override // defpackage.x37
    public final Object lock(Object obj, mj2 mj2Var) {
        boolean zTryLock = tryLock(obj);
        oab oabVar = oab.a;
        if (!zTryLock) {
            rj1 rj1VarF = i6c.F(rk3.y(mj2Var));
            try {
                y37 y37Var = new y37(this, rj1VarF, obj);
                while (true) {
                    int andDecrement = ke9.H.getAndDecrement(this);
                    if (andDecrement <= this.D) {
                        if (andDecrement > 0) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = L;
                            c47 c47Var = y37Var.F;
                            atomicReferenceFieldUpdater.set(c47Var, y37Var.E);
                            rj1 rj1Var = y37Var.D;
                            rj1Var.D(oabVar, rj1Var.F, new r70(new ka6(c47Var, y37Var, (byte) 4), (byte) 3));
                            break;
                        }
                        if (b(y37Var)) {
                            break;
                        }
                    }
                }
                Object objS = rj1VarF.s();
                il2 il2Var = il2.D;
                if (objS != il2Var) {
                    objS = oabVar;
                }
                if (objS == il2Var) {
                    return objS;
                }
            } catch (Throwable th) {
                rj1VarF.B();
                throw th;
            }
        }
        return oabVar;
    }

    public final String toString() {
        return "Mutex@" + is2.r(this) + "[isLocked=" + isLocked() + ",owner=" + tj0.a.getObjectVolatile(this, M) + s1.END_LIST;
    }

    @Override // defpackage.x37
    public final boolean tryLock(Object obj) {
        c47 c47Var;
        char c;
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = ke9.I;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > this.D) {
                while (true) {
                    Unsafe unsafe2 = tj0.a;
                    long j2 = ke9.I;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    int i = this.D;
                    if (intVolatile2 <= i) {
                        c47Var = this;
                        break;
                    }
                    c47 c47Var2 = this;
                    c47Var = c47Var2;
                    if (unsafe2.compareAndSwapInt(c47Var2, j2, intVolatile2, i)) {
                        break;
                    }
                    this = c47Var;
                }
            } else {
                c47Var = this;
                long j3 = M;
                if (intVolatile <= 0) {
                    if (obj == null) {
                        break;
                    }
                    while (true) {
                        if (!c47Var.isLocked()) {
                            c = 0;
                            break;
                        }
                        Object objectVolatile = tj0.a.getObjectVolatile(c47Var, j3);
                        if (objectVolatile != ol.d) {
                            if (objectVolatile != obj) {
                                c = 2;
                                break;
                            }
                            c = 1;
                            break;
                        }
                    }
                    if (c == 1) {
                        fi3.n(rz1.k(obj, "This mutex is already locked by the specified owner: "));
                        return false;
                    }
                    if (c == 2) {
                        break;
                    }
                } else if (unsafe.compareAndSwapInt(c47Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(c47Var, j3, obj);
                    return true;
                }
            }
            this = c47Var;
        }
        return false;
    }

    @Override // defpackage.x37
    public final void unlock(Object obj) {
        while (this.isLocked()) {
            Unsafe unsafe = tj0.a;
            long j = M;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            pc pcVar = ol.d;
            if (objectVolatile != pcVar) {
                if (objectVolatile != obj && obj != null) {
                    rj6.q("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    c47 c47Var = this;
                    if (tj0.a.compareAndSwapObject(c47Var, M, objectVolatile, pcVar)) {
                        c47Var.c();
                        return;
                    } else {
                        if (tj0.a.getObjectVolatile(c47Var, j) != objectVolatile) {
                            this = c47Var;
                            break;
                        }
                        this = c47Var;
                    }
                }
            }
        }
        fi3.n("This mutex is not locked");
    }
}
