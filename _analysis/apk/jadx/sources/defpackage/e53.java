package defpackage;

import android.util.Log;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e53 {
    public static boolean a = true;
    public static boolean b = true;
    public static boolean c = true;
    public static boolean d = true;
    public static final boolean e;
    public static final HashMap f;

    static {
        HashMap map = new HashMap();
        f = map;
        if (map.size() == 0) {
            map.put(d53.D, new f53("i"));
            map.put(d53.E, new f53("d"));
            map.put(d53.F, new f53("w"));
            map.put(d53.G, new f53("e"));
        }
        if (new File("/data/local/tmp/UnityAdsForceDebugMode").exists()) {
            e = true;
        }
    }

    public static void a(String str) {
        if (d || e) {
            if (str.length() <= 3072) {
                if (str.length() == 0) {
                    str = "DO NOT USE EMPTY MESSAGES, use DeviceLog.entered() instead";
                }
                e(d53.E, str);
            } else {
                a(str.substring(0, 3072));
                if (str.length() < 30720) {
                    a(str.substring(3072));
                }
            }
        }
    }

    public static void b(String str, Object... objArr) {
        if (d || e) {
            a(String.format(str, objArr));
        }
    }

    public static void c(String str) {
        if (str.length() == 0) {
            str = "DO NOT USE EMPTY MESSAGES, use DeviceLog.entered() instead";
        }
        e(d53.G, str);
    }

    public static void d(String str, Exception exc) {
        String str2 = str + ": " + exc.getMessage();
        if (exc.getCause() != null) {
            str2 = str2 + ": " + exc.getCause().getMessage();
        }
        e(d53.G, str2);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    public static void e(d53 d53Var, String str) {
        boolean z;
        yx1 yx1Var;
        Method method;
        int iOrdinal = d53Var.ordinal();
        if (iOrdinal == 0) {
            z = c;
        } else if (iOrdinal == 1) {
            z = d;
        } else if (iOrdinal != 2) {
            z = iOrdinal != 3 ? true : a;
        } else {
            z = b;
        }
        if (e) {
            z = true;
        }
        if (z) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            f53 f53Var = (f53) f.get(d53Var);
            if (f53Var != null) {
                boolean z2 = false;
                int i = 0;
                boolean z3 = false;
                while (i < stackTrace.length) {
                    StackTraceElement stackTraceElement = stackTrace[i];
                    if (stackTraceElement.getClassName().equals(e53.class.getName())) {
                        z3 = true;
                    }
                    if (!stackTraceElement.getClassName().equals(e53.class.getName()) && z3) {
                        break;
                    } else {
                        i++;
                    }
                }
                StackTraceElement stackTraceElement2 = i < stackTrace.length ? stackTrace[i] : null;
                if (stackTraceElement2 != null) {
                    yx1Var = new yx1((byte) 15, z2);
                    yx1Var.E = f53Var;
                    yx1Var.F = str;
                    yx1Var.G = stackTraceElement2;
                } else {
                    yx1Var = null;
                }
            } else {
                yx1Var = null;
            }
            if (yx1Var != null) {
                try {
                    method = Log.class.getMethod(((f53) yx1Var.E).a, String.class, String.class);
                } catch (Exception unused) {
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(null, "UnityAds", yx1Var.v());
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }
}
