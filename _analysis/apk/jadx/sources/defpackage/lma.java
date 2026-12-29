package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lma {
    public static final ThreadLocal a = new ThreadLocal();

    public static vs3 a() {
        ThreadLocal threadLocal = a;
        vs3 vs3Var = (vs3) threadLocal.get();
        if (vs3Var != null) {
            return vs3Var;
        }
        k41 k41Var = new k41(Thread.currentThread());
        threadLocal.set(k41Var);
        return k41Var;
    }
}
