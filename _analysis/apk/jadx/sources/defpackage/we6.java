package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class we6 {
    public static final /* synthetic */ long D;
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = tj0.a;
        D = unsafe.objectFieldOffset(we6.class.getDeclaredField("_next$volatile"));
        E = unsafe.objectFieldOffset(we6.class.getDeclaredField("_prev$volatile"));
        F = unsafe.objectFieldOffset(we6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(we6 we6Var, int i) {
        we6 we6Var2;
        we6 we6Var3;
        while (true) {
            we6 we6VarI = this.i();
            if (we6VarI instanceof pa6) {
                return (((pa6) we6VarI).G & i) == 0 && we6VarI.c(we6Var, i);
            }
            Unsafe unsafe = tj0.a;
            unsafe.putObjectVolatile(we6Var, E, we6VarI);
            long j = D;
            unsafe.putObjectVolatile(we6Var, j, this);
            while (true) {
                Unsafe unsafe2 = tj0.a;
                we6Var2 = this;
                we6Var3 = we6Var;
                if (unsafe2.compareAndSwapObject(we6VarI, D, we6Var2, we6Var3)) {
                    we6Var3.f(we6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(we6VarI, j) != we6Var2) {
                    break;
                }
                this = we6Var2;
                we6Var = we6Var3;
            }
            this = we6Var2;
            we6Var = we6Var3;
        }
    }

    public final we6 d() {
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = E;
            we6 we6Var = (we6) unsafe.getObjectVolatile(this, j);
            we6 we6Var2 = null;
            we6 we6Var3 = we6Var;
            while (true) {
                if (we6Var3 == null) {
                    rj6.h();
                    return null;
                }
                Unsafe unsafe2 = tj0.a;
                long j2 = D;
                Object objectVolatile = unsafe2.getObjectVolatile(we6Var3, j2);
                if (objectVolatile == this) {
                    if (we6Var != we6Var3) {
                        while (true) {
                            Unsafe unsafe3 = tj0.a;
                            we6 we6Var4 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(we6Var4, E, we6Var, we6Var3);
                            we6 we6Var5 = we6Var;
                            this = we6Var4;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(this, j) != we6Var5) {
                                    break;
                                }
                                this = this;
                                we6Var = we6Var5;
                            }
                        }
                    }
                    return we6Var3;
                }
                we6Var = we6Var;
                this = this;
                if (this.j()) {
                    return null;
                }
                if (!(objectVolatile instanceof mt8)) {
                    objectVolatile.getClass();
                    we6Var2 = we6Var3;
                    we6Var3 = (we6) objectVolatile;
                } else if (we6Var2 != null) {
                    we6 we6Var6 = ((mt8) objectVolatile).a;
                    while (true) {
                        we6 we6Var7 = we6Var3;
                        Unsafe unsafe4 = tj0.a;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(we6Var2, D, we6Var7, we6Var6);
                        we6Var3 = we6Var7;
                        if (zCompareAndSwapObject2) {
                            we6Var3 = we6Var2;
                            we6Var2 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(we6Var2, j2) != we6Var3) {
                            break;
                        }
                    }
                } else {
                    if (we6Var3 == null) {
                        rj6.h();
                        return null;
                    }
                    we6Var3 = (we6) unsafe2.getObjectVolatile(we6Var3, j);
                }
            }
            this = this;
        }
    }

    public final void f(we6 we6Var) {
        we6 we6Var2;
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = E;
            we6 we6Var3 = (we6) unsafe.getObjectVolatile(we6Var, j);
            if (this.g() != we6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = tj0.a;
                we6Var2 = this;
                we6 we6Var4 = we6Var;
                if (unsafe2.compareAndSwapObject(we6Var4, E, we6Var3, we6Var2)) {
                    if (we6Var2.j()) {
                        we6Var4.d();
                        return;
                    }
                    return;
                } else {
                    we6Var = we6Var4;
                    if (unsafe2.getObjectVolatile(we6Var4, j) != we6Var3) {
                        break;
                    } else {
                        this = we6Var2;
                    }
                }
            }
            this = we6Var2;
        }
    }

    public final Object g() {
        return tj0.a.getObjectVolatile(this, D);
    }

    public final we6 h() {
        Object objG = g();
        mt8 mt8Var = objG instanceof mt8 ? (mt8) objG : null;
        if (mt8Var != null) {
            return mt8Var.a;
        }
        objG.getClass();
        return (we6) objG;
    }

    public final we6 i() {
        we6 we6VarD = d();
        if (we6VarD != null) {
            return we6VarD;
        }
        Unsafe unsafe = tj0.a;
        long j = E;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            we6 we6Var = (we6) objectVolatile;
            if (!we6Var.j()) {
                return we6Var;
            }
            objectVolatile = tj0.a.getObjectVolatile(we6Var, j);
        }
    }

    public boolean j() {
        return g() instanceof mt8;
    }

    public String toString() {
        return new bl3(this, is2.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1, (byte) 4) + '@' + is2.r(this);
    }
}
