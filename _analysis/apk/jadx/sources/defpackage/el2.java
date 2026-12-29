package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class el2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater L = AtomicIntegerFieldUpdater.newUpdater(el2.class, "workerCtl$volatile");
    public static final /* synthetic */ long M = tj0.a.objectFieldOffset(el2.class.getDeclaredField("workerCtl$volatile"));
    public final pwb D;
    public final yo8 E;
    public fl2 F;
    public long G;
    public long H;
    public int I;
    public boolean J;
    public final /* synthetic */ gl2 K;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public el2(gl2 gl2Var, int i) {
        this.K = gl2Var;
        setDaemon(true);
        setContextClassLoader(gl2.class.getClassLoader());
        this.D = new pwb();
        this.E = new yo8();
        this.F = fl2.G;
        this.nextParkedWorker = gl2.N;
        int iNanoTime = (int) System.nanoTime();
        this.I = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final rda a(boolean z) {
        rda rdaVarE;
        rda rdaVarE2;
        long j;
        Unsafe unsafe;
        fl2 fl2Var = this.F;
        gl2 gl2Var = this.K;
        rda rdaVar = null;
        pwb pwbVar = this.D;
        fl2 fl2Var2 = fl2.D;
        if (fl2Var != fl2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = gl2.L;
            do {
                j = atomicLongFieldUpdater.get(gl2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    pwbVar.getClass();
                    long j2 = pwb.f;
                    loop1: while (true) {
                        Unsafe unsafe2 = tj0.a;
                        rda rdaVar2 = (rda) unsafe2.getObjectVolatile(pwbVar, j2);
                        if (rdaVar2 == null || !rdaVar2.E) {
                            int intVolatile = unsafe2.getIntVolatile(pwbVar, pwb.e);
                            int intVolatile2 = unsafe2.getIntVolatile(pwbVar, pwb.g);
                            while (intVolatile != intVolatile2 && tj0.a.getIntVolatile(pwbVar, pwb.d) != 0) {
                                intVolatile2--;
                                rda rdaVarD = pwbVar.d(intVolatile2, true);
                                if (rdaVarD != null) {
                                    rdaVar = rdaVarD;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            unsafe = tj0.a;
                            if (unsafe.compareAndSwapObject(pwbVar, pwb.f, rdaVar2, (Object) null)) {
                                rdaVar = rdaVar2;
                                break loop1;
                            }
                        } while (unsafe.getObjectVolatile(pwbVar, j2) == rdaVar2);
                    }
                    if (rdaVar != null) {
                        return rdaVar;
                    }
                    rda rdaVar3 = (rda) gl2Var.I.d();
                    return rdaVar3 == null ? i(1) : rdaVar3;
                }
            } while (!gl2.L.compareAndSet(gl2Var, j, j - 4398046511104L));
            this.F = fl2Var2;
        }
        if (z) {
            boolean z2 = d(gl2Var.D << 1) == 0;
            if (z2 && (rdaVarE2 = e()) != null) {
                return rdaVarE2;
            }
            pwbVar.getClass();
            rda rdaVarC = (rda) tj0.a.getAndSetObject(pwbVar, pwb.f, (Object) null);
            if (rdaVarC == null) {
                rdaVarC = pwbVar.c();
            }
            if (rdaVarC != null) {
                return rdaVarC;
            }
            if (!z2 && (rdaVarE = e()) != null) {
                return rdaVarE;
            }
        } else {
            rda rdaVarE3 = e();
            if (rdaVarE3 != null) {
                return rdaVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.I;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.I = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    public final rda e() {
        int iD = d(2);
        gl2 gl2Var = this.K;
        dk4 dk4Var = gl2Var.I;
        dk4 dk4Var2 = gl2Var.H;
        if (iD == 0) {
            rda rdaVar = (rda) dk4Var2.d();
            return rdaVar != null ? rdaVar : (rda) dk4Var.d();
        }
        rda rdaVar2 = (rda) dk4Var.d();
        return rdaVar2 != null ? rdaVar2 : (rda) dk4Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.K.G);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(fl2 fl2Var) {
        fl2 fl2Var2 = this.F;
        boolean z = fl2Var2 == fl2.D;
        if (z) {
            gl2.L.addAndGet(this.K, 4398046511104L);
        }
        if (fl2Var2 != fl2Var) {
            this.F = fl2Var;
        }
        return z;
    }

    public final rda i(int i) {
        int i2;
        long j;
        rda rdaVarC;
        long j2;
        long j3;
        Unsafe unsafe;
        AtomicLongFieldUpdater atomicLongFieldUpdater = gl2.L;
        gl2 gl2Var = this.K;
        int i3 = (int) (atomicLongFieldUpdater.get(gl2Var) & 2097151);
        rda rdaVar = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            iD++;
            if (iD > i3) {
                iD = 1;
            }
            el2 el2Var = (el2) gl2Var.J.b(iD);
            if (el2Var == null || el2Var == this) {
                i2 = i3;
            } else {
                pwb pwbVar = el2Var.D;
                pwbVar.getClass();
                if (i != 3) {
                    boolean z = i == 1;
                    Unsafe unsafe2 = tj0.a;
                    j = 0;
                    int intVolatile = unsafe2.getIntVolatile(pwbVar, pwb.e);
                    int intVolatile2 = unsafe2.getIntVolatile(pwbVar, pwb.g);
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i3;
                                if (tj0.a.getIntVolatile(pwbVar, pwb.d) == 0) {
                                }
                            } else {
                                i2 = i3;
                            }
                            int i5 = intVolatile + 1;
                            rda rdaVarD = pwbVar.d(intVolatile, z);
                            if (rdaVarD != null) {
                                rdaVarC = rdaVarD;
                                break;
                            }
                            intVolatile = i5;
                            i3 = i2;
                        } else {
                            i2 = i3;
                        }
                        rdaVarC = rdaVar;
                        break;
                    }
                } else {
                    rdaVarC = pwbVar.c();
                    i2 = i3;
                    j = 0;
                }
                yo8 yo8Var = this.E;
                if (rdaVarC == null) {
                    j2 = -1;
                    long j4 = pwb.f;
                    while (true) {
                        rda rdaVar2 = (rda) tj0.a.getObjectVolatile(pwbVar, j4);
                        if (rdaVar2 != null) {
                            if (((rdaVar2.E ? 1 : 2) & i) != 0) {
                                zda.f.getClass();
                                pwb pwbVar2 = pwbVar;
                                long jNanoTime = System.nanoTime() - rdaVar2.D;
                                long j5 = zda.b;
                                if (jNanoTime < j5) {
                                    j3 = j5 - jNanoTime;
                                    break;
                                }
                                do {
                                    unsafe = tj0.a;
                                    if (unsafe.compareAndSwapObject(pwbVar2, pwb.f, rdaVar2, (Object) null)) {
                                        yo8Var.D = rdaVar2;
                                        j3 = -1;
                                        break;
                                    }
                                } while (unsafe.getObjectVolatile(pwbVar2, j4) == rdaVar2);
                                pwbVar = pwbVar2;
                            }
                        }
                        j3 = -2;
                        break;
                    }
                } else {
                    yo8Var.D = rdaVarC;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    rda rdaVar3 = (rda) yo8Var.D;
                    yo8Var.D = null;
                    return rdaVar3;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i4++;
            i3 = i2;
            rdaVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.H = jMin;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0127 A[DONT_GENERATE] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (gl2.M.get(this.K) == 1) {
                    break loop0;
                }
                fl2 fl2Var = this.F;
                fl2 fl2Var2 = fl2.H;
                if (fl2Var == fl2Var2) {
                    break loop0;
                }
                rda rdaVarA = a(this.J);
                if (rdaVarA != null) {
                    this.H = 0L;
                    gl2 gl2Var = this.K;
                    this.G = 0L;
                    if (this.F == fl2.F) {
                        this.F = fl2.E;
                    }
                    if (!rdaVarA.E) {
                        try {
                            rdaVarA.run();
                            break;
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                            break;
                        }
                    }
                    if (h(fl2.E) && !gl2Var.l() && !gl2Var.k(gl2.L.get(gl2Var))) {
                        gl2Var.l();
                    }
                    try {
                        rdaVarA.run();
                    } catch (Throwable th2) {
                        Thread threadCurrentThread2 = Thread.currentThread();
                        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                    }
                    gl2.L.addAndGet(gl2Var, -2097152L);
                    if (this.F == fl2Var2) {
                        break;
                    }
                    this.F = fl2.G;
                    break;
                }
                this.J = false;
                if (this.H == 0) {
                    Object obj = this.nextParkedWorker;
                    pc pcVar = gl2.N;
                    if (obj != pcVar) {
                        int i = -1;
                        tj0.a.putIntVolatile(this, M, -1);
                        while (this.nextParkedWorker != gl2.N) {
                            Unsafe unsafe = tj0.a;
                            long j = M;
                            if (unsafe.getIntVolatile(this, j) != i) {
                                break;
                            }
                            gl2 gl2Var2 = this.K;
                            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = gl2.M;
                            if (atomicIntegerFieldUpdater.get(gl2Var2) == 1) {
                                break;
                            }
                            fl2 fl2Var3 = this.F;
                            fl2 fl2Var4 = fl2.H;
                            if (fl2Var3 == fl2Var4) {
                                break;
                            }
                            h(fl2.F);
                            Thread.interrupted();
                            if (this.G == 0) {
                                this.G = System.nanoTime() + this.K.F;
                            }
                            LockSupport.parkNanos(this.K.F);
                            if (System.nanoTime() - this.G >= 0) {
                                this.G = 0L;
                                gl2 gl2Var3 = this.K;
                                synchronized (gl2Var3.J) {
                                    if (!(atomicIntegerFieldUpdater.get(gl2Var3) == 1)) {
                                        AtomicLongFieldUpdater atomicLongFieldUpdater = gl2.L;
                                        if (((int) (atomicLongFieldUpdater.get(gl2Var3) & 2097151)) > gl2Var3.D && unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                            int i2 = this.indexInArray;
                                            f(0);
                                            gl2Var3.i(this, i2, 0);
                                            int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(gl2Var3) & 2097151);
                                            if (andDecrement != i2) {
                                                Object objB = gl2Var3.J.b(andDecrement);
                                                objB.getClass();
                                                el2 el2Var = (el2) objB;
                                                gl2Var3.J.c(i2, el2Var);
                                                el2Var.f(i2);
                                                gl2Var3.i(el2Var, andDecrement, i2);
                                            }
                                            gl2Var3.J.c(andDecrement, null);
                                            this.F = fl2Var4;
                                        }
                                    }
                                }
                            }
                            i = -1;
                        }
                    } else {
                        gl2 gl2Var4 = this.K;
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = gl2.K;
                        if (this.nextParkedWorker == pcVar) {
                            while (true) {
                                long j2 = atomicLongFieldUpdater2.get(gl2Var4);
                                int i3 = this.indexInArray;
                                this.nextParkedWorker = gl2Var4.J.b((int) (j2 & 2097151));
                                gl2 gl2Var5 = gl2Var4;
                                AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                if (!atomicLongFieldUpdater3.compareAndSet(gl2Var5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i3))) {
                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                    gl2Var4 = gl2Var5;
                                }
                            }
                        }
                    }
                } else {
                    if (z) {
                        h(fl2.F);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.H);
                        this.H = 0L;
                        break;
                    }
                    z = true;
                }
            }
        }
        h(fl2.H);
    }
}
