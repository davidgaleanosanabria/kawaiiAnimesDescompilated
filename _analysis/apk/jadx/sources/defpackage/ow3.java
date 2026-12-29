package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ow3 {
    public static volatile ow3 a;
    public static final ow3 b;

    static {
        ow3 ow3Var = new ow3();
        Map map = Collections.EMPTY_MAP;
        b = ow3Var;
    }

    public static ow3 a() {
        ow3 ow3Var;
        ow3 ow3Var2 = a;
        if (ow3Var2 != null) {
            return ow3Var2;
        }
        synchronized (ow3.class) {
            ow3Var = a;
            if (ow3Var == null) {
                Class cls = kw3.a;
                ow3 ow3Var3 = null;
                if (cls != null) {
                    try {
                        ow3Var3 = (ow3) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                ow3Var = ow3Var3 != null ? ow3Var3 : b;
                a = ow3Var;
            }
        }
        return ow3Var;
    }
}
