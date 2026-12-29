package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rw3 {
    public static volatile rw3 a;
    public static final rw3 b;

    static {
        rw3 rw3Var = new rw3();
        Map map = Collections.EMPTY_MAP;
        b = rw3Var;
    }

    public static rw3 a() {
        rw3 rw3Var;
        Class cls = sh.a;
        rw3 rw3Var2 = a;
        if (rw3Var2 != null) {
            return rw3Var2;
        }
        synchronized (rw3.class) {
            rw3Var = a;
            if (rw3Var == null) {
                Class cls2 = mw3.a;
                rw3 rw3Var3 = null;
                if (cls2 != null) {
                    try {
                        rw3Var3 = (rw3) cls2.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                rw3Var = rw3Var3 != null ? rw3Var3 : b;
                a = rw3Var;
            }
        }
        return rw3Var;
    }
}
