package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class xe6 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater D = AtomicReferenceFieldUpdater.newUpdater(xe6.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater E;
    public static final /* synthetic */ AtomicReferenceFieldUpdater F;
    public static final /* synthetic */ long G;
    public static final /* synthetic */ long H;
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object removedRef = null;

    static {
        Unsafe unsafe = tj0.a;
        G = unsafe.objectFieldOffset(xe6.class.getDeclaredField("_next"));
        E = AtomicReferenceFieldUpdater.newUpdater(xe6.class, Object.class, "_prev");
        H = unsafe.objectFieldOffset(xe6.class.getDeclaredField("_prev"));
        F = AtomicReferenceFieldUpdater.newUpdater(xe6.class, Object.class, "removedRef");
    }

    public final void a() {
        Unsafe unsafe;
        long j;
        Object obj;
        Unsafe unsafe2;
        long j2;
        xe6 xe6VarU0;
        Unsafe unsafe3;
        long j3;
        while (true) {
            Object obj2 = this._next;
            if ((obj2 instanceof nt8) || obj2 == this) {
                return;
            }
            obj2.getClass();
            xe6 xe6Var = (xe6) obj2;
            nt8 nt8Var = (nt8) xe6Var.removedRef;
            if (nt8Var == null) {
                nt8Var = new nt8(xe6Var);
                F.lazySet(xe6Var, nt8Var);
            }
            nt8 nt8Var2 = nt8Var;
            do {
                unsafe = tj0.a;
                j = G;
                if (unsafe.compareAndSwapObject(this, j, obj2, nt8Var2)) {
                    xe6 xe6VarC = c();
                    Object obj3 = this._next;
                    obj3.getClass();
                    xe6 xe6Var2 = xe6VarC;
                    xe6 xe6Var3 = ((nt8) obj3).a;
                    loop2: while (true) {
                        xe6 xe6Var4 = null;
                        while (true) {
                            Object obj4 = xe6Var3._next;
                            if (obj4 instanceof nt8) {
                                xe6Var3.c();
                                xe6Var3 = ((nt8) obj4).a;
                            } else {
                                obj = xe6Var2._next;
                                if (obj instanceof nt8) {
                                    if (xe6Var4 != null) {
                                        break;
                                    } else {
                                        xe6VarU0 = ik1.u0(xe6Var2._prev);
                                    }
                                } else if (obj != this) {
                                    obj.getClass();
                                    xe6VarU0 = (xe6) obj;
                                    if (xe6VarU0 == xe6Var3) {
                                        break loop2;
                                    } else {
                                        xe6Var4 = xe6Var2;
                                    }
                                } else {
                                    do {
                                        unsafe3 = tj0.a;
                                        j3 = G;
                                        xe6 xe6Var5 = xe6Var3;
                                        if (unsafe3.compareAndSwapObject(xe6Var2, j3, this, xe6Var3)) {
                                            break loop2;
                                        } else {
                                            xe6Var3 = xe6Var5;
                                        }
                                    } while (unsafe3.getObjectVolatile(xe6Var2, j3) == this);
                                }
                                xe6Var2 = xe6VarU0;
                            }
                        }
                        xe6Var2.c();
                        xe6 xe6Var6 = ((nt8) obj).a;
                        do {
                            unsafe2 = tj0.a;
                            j2 = G;
                            if (unsafe2.compareAndSwapObject(xe6Var4, j2, xe6Var2, xe6Var6)) {
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(xe6Var4, j2) == xe6Var2);
                        xe6Var2 = xe6Var4;
                    }
                    xe6Var.b(ik1.u0(this._prev));
                    return;
                }
            } while (unsafe.getObjectVolatile(this, j) == obj2);
        }
    }

    public final void b(xe6 xe6Var) {
        xe6 xe6Var2;
        xe6 xe6Var3;
        xe6 xe6VarU0 = xe6Var;
        xe6 xe6Var4 = null;
        while (true) {
            Object obj = xe6VarU0._next;
            if (obj == null) {
                return;
            }
            if (!(obj instanceof nt8)) {
                xe6 xe6Var5 = xe6Var4;
                xe6 xe6Var6 = xe6VarU0;
                Object obj2 = this._prev;
                if (obj2 instanceof nt8) {
                    return;
                }
                if (obj != this) {
                    obj.getClass();
                    xe6VarU0 = (xe6) obj;
                    xe6Var4 = xe6Var6;
                } else {
                    if (obj2 == xe6Var6) {
                        return;
                    }
                    while (true) {
                        Unsafe unsafe = tj0.a;
                        long j = H;
                        xe6Var3 = this;
                        boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(xe6Var3, j, obj2, xe6Var6);
                        Object obj3 = obj2;
                        xe6VarU0 = xe6Var6;
                        if (zCompareAndSwapObject) {
                            if (xe6VarU0._prev instanceof nt8) {
                                break;
                            } else {
                                return;
                            }
                        } else {
                            if (unsafe.getObjectVolatile(xe6Var3, j) != obj3) {
                                break;
                            }
                            this = xe6Var3;
                            xe6Var6 = xe6VarU0;
                            obj2 = obj3;
                        }
                    }
                    this = xe6Var3;
                    xe6Var4 = xe6Var5;
                }
            } else if (xe6Var4 != null) {
                xe6VarU0.c();
                xe6 xe6Var7 = ((nt8) obj).a;
                while (true) {
                    Unsafe unsafe2 = tj0.a;
                    long j2 = G;
                    xe6Var2 = xe6Var4;
                    if (unsafe2.compareAndSwapObject(xe6Var4, j2, xe6VarU0, xe6Var7) || unsafe2.getObjectVolatile(xe6Var2, j2) != xe6VarU0) {
                        break;
                    } else {
                        xe6Var4 = xe6Var2;
                    }
                }
                xe6Var4 = null;
                xe6VarU0 = xe6Var2;
            } else {
                xe6VarU0 = ik1.u0(xe6VarU0._prev);
            }
        }
    }

    public final xe6 c() {
        xe6 xe6VarU0;
        xe6 xe6Var;
        while (true) {
            Object obj = this._prev;
            if (obj instanceof nt8) {
                return ((nt8) obj).a;
            }
            if (obj == this) {
                xe6VarU0 = this;
                while (!(xe6VarU0 instanceof ve6)) {
                    xe6VarU0 = ik1.u0(xe6VarU0._next);
                    if (xe6VarU0 == this) {
                        fi3.n("Cannot loop to this while looking for list head");
                        return null;
                    }
                }
            } else {
                obj.getClass();
                xe6VarU0 = (xe6) obj;
            }
            nt8 nt8Var = (nt8) xe6VarU0.removedRef;
            if (nt8Var == null) {
                nt8Var = new nt8(xe6VarU0);
                F.lazySet(xe6VarU0, nt8Var);
            }
            nt8 nt8Var2 = nt8Var;
            while (true) {
                Unsafe unsafe = tj0.a;
                long j = H;
                xe6Var = this;
                if (unsafe.compareAndSwapObject(xe6Var, j, obj, nt8Var2)) {
                    return (xe6) obj;
                }
                if (unsafe.getObjectVolatile(xe6Var, j) != obj) {
                    break;
                }
                this = xe6Var;
            }
            this = xe6Var;
        }
    }

    public final String toString() {
        return pq8.a.b(getClass()).m() + '@' + hashCode();
    }
}
