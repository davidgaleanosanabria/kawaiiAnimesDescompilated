package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lj0 {
    private static final int MAX_CHARS_IN_POOL;

    static {
        Object tw8Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            tw8Var = property != null ? y5a.D0(10, property) : null;
        } catch (Throwable th) {
            tw8Var = new tw8(th);
        }
        Integer num = (Integer) (tw8Var instanceof tw8 ? null : tw8Var);
        MAX_CHARS_IN_POOL = num != null ? num.intValue() : 2097152;
    }
}
