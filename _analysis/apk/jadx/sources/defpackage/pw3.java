package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pw3 {
    public static volatile pw3 a;
    public static final pw3 b;

    static {
        pw3 pw3Var = new pw3();
        Map map = Collections.EMPTY_MAP;
        b = pw3Var;
    }

    public static pw3 a() {
        pw3 pw3Var;
        pw3 pw3Var2 = a;
        if (pw3Var2 != null) {
            return pw3Var2;
        }
        synchronized (pw3.class) {
            pw3Var = a;
            if (pw3Var == null) {
                Class cls = lw3.a;
                pw3 pw3Var3 = null;
                if (cls != null) {
                    try {
                        pw3Var3 = (pw3) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                pw3Var = pw3Var3 != null ? pw3Var3 : b;
                a = pw3Var;
            }
        }
        return pw3Var;
    }
}
