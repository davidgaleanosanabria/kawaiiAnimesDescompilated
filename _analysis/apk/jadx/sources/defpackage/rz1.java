package defpackage;

import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class rz1 implements hi3 {
    public static /* synthetic */ byte a(int i) {
        byte b = 1;
        if (i != 1) {
            b = 2;
            if (i != 2) {
                b = 3;
                if (i != 3) {
                    if (i == 4) {
                        return (byte) 4;
                    }
                    throw null;
                }
            }
        }
        return b;
    }

    public static int c(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int d(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int e(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int f(int i, long j, int i2) {
        return i2 - (Long.numberOfLeadingZeros(j) * i);
    }

    public static b72 g(String str) {
        ee2.b(str);
        return new b72((byte) 4);
    }

    public static q94 h(yf4 yf4Var) {
        q94 q94Var = new q94();
        yf4Var.w0(q94Var);
        return q94Var;
    }

    public static Object i(yf4 yf4Var, int i, boolean z, lwa lwaVar) {
        yf4Var.n0(i);
        yf4Var.t(z);
        return lwaVar.a();
    }

    public static String j(int i, String str) {
        return i + str;
    }

    public static String k(Object obj, String str) {
        return (str + obj).toString();
    }

    public static String l(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String m(StringBuilder sb, String str) {
        return str + ((Object) sb);
    }

    public static String n(StringBuilder sb, String str, int i) {
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public static String o(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String p(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder q(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder r(String str, float f, String str2, float f2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder s(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static Set t(long j, long j2, String str) {
        return is2.C(new pv8(j, j2, str));
    }

    public static void u(int i, yf4 yf4Var, pb2 pb2Var, yf4 yf4Var2, ra1 ra1Var) {
        y28.C(yf4Var, Integer.valueOf(i), pb2Var);
        y28.B(yf4Var2, ra1Var);
    }

    public static void v(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    public static /* synthetic */ void w(Object obj) {
        if (obj == null) {
            return;
        }
        rj6.h();
    }

    public static void x(StringBuilder sb, float f, String str, float f2, String str2) {
        sb.append(f);
        sb.append(str);
        sb.append(f2);
        sb.append(str2);
    }

    public static void y(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void z(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }
}
