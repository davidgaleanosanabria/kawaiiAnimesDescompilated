package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class bf6 {
    public static final /* synthetic */ long a = tj0.a.objectFieldOffset(bf6.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new df6(8, false);

    public final boolean a(Runnable runnable) {
        bf6 bf6Var;
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = a;
            df6 df6Var = (df6) unsafe.getObjectVolatile(this, j);
            int iA = df6Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                df6 df6VarC = df6Var.c();
                while (true) {
                    Unsafe unsafe2 = tj0.a;
                    bf6Var = this;
                    if (unsafe2.compareAndSwapObject(bf6Var, a, df6Var, df6VarC) || unsafe2.getObjectVolatile(bf6Var, j) != df6Var) {
                        break;
                    }
                    this = bf6Var;
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                bf6Var = this;
            }
            this = bf6Var;
        }
    }

    public final void b() {
        bf6 bf6Var;
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = a;
            df6 df6Var = (df6) unsafe.getObjectVolatile(this, j);
            if (df6Var.b()) {
                return;
            }
            df6 df6VarC = df6Var.c();
            while (true) {
                bf6Var = this;
                if (tj0.a.compareAndSwapObject(bf6Var, a, df6Var, df6VarC) || tj0.a.getObjectVolatile(bf6Var, j) != df6Var) {
                    break;
                } else {
                    this = bf6Var;
                }
            }
            this = bf6Var;
        }
    }

    public final int c() {
        df6 df6Var = (df6) tj0.a.getObjectVolatile(this, a);
        df6Var.getClass();
        long longVolatile = tj0.a.getLongVolatile(df6Var, df6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        bf6 bf6Var;
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = a;
            df6 df6Var = (df6) unsafe.getObjectVolatile(this, j);
            Object objD = df6Var.d();
            if (objD != df6.e) {
                return objD;
            }
            df6 df6VarC = df6Var.c();
            while (true) {
                bf6Var = this;
                if (tj0.a.compareAndSwapObject(bf6Var, a, df6Var, df6VarC) || tj0.a.getObjectVolatile(bf6Var, j) != df6Var) {
                    break;
                }
                this = bf6Var;
            }
            this = bf6Var;
        }
    }
}
