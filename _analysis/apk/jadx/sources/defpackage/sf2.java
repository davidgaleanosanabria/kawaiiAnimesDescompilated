package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sf2 {
    public static final /* synthetic */ long D;
    public static final /* synthetic */ long E;
    public static final /* synthetic */ int F = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = tj0.a;
        D = unsafe.objectFieldOffset(sf2.class.getDeclaredField("_next$volatile"));
        E = unsafe.objectFieldOffset(sf2.class.getDeclaredField("_prev$volatile"));
    }

    public sf2(qb9 qb9Var) {
        this._prev$volatile = qb9Var;
    }

    public final void b() {
        tj0.a.putObjectVolatile(this, E, (Object) null);
    }

    public final sf2 c() {
        Object objectVolatile = tj0.a.getObjectVolatile(this, D);
        if (objectVolatile == qh8.a) {
            return null;
        }
        return (sf2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        sf2 sf2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = tj0.a;
            long j = E;
            sf2 sf2Var2 = (sf2) unsafe2.getObjectVolatile(this, j);
            while (sf2Var2 != null && sf2Var2.d()) {
                sf2Var2 = (sf2) tj0.a.getObjectVolatile(sf2Var2, j);
            }
            sf2 sf2VarC = c();
            sf2VarC.getClass();
            do {
                sf2Var = sf2VarC;
                if (!sf2Var.d()) {
                    break;
                } else {
                    sf2VarC = sf2Var.c();
                }
            } while (sf2VarC != null);
            while (true) {
                Object objectVolatile = tj0.a.getObjectVolatile(sf2Var, j);
                sf2 sf2Var3 = ((sf2) objectVolatile) == null ? null : sf2Var2;
                while (true) {
                    unsafe = tj0.a;
                    if (unsafe.compareAndSwapObject(sf2Var, E, objectVolatile, sf2Var3)) {
                        break;
                    } else if (unsafe.getObjectVolatile(sf2Var, j) != objectVolatile) {
                    }
                }
            }
            if (sf2Var2 != null) {
                unsafe.putObjectVolatile(sf2Var2, D, sf2Var);
            }
            if (!sf2Var.d() || sf2Var.c() == null) {
                if (sf2Var2 == null || !sf2Var2.d()) {
                    return;
                }
            }
        }
    }
}
