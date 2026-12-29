package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hb6 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};

    public static /* synthetic */ String A(int i) {
        if (i == 1) {
            return "DECLARATION";
        }
        if (i == 2) {
            return "FAKE_OVERRIDE";
        }
        if (i != 3) {
            return i != 4 ? s1.NULL : "SYNTHESIZED";
        }
        return "DELEGATION";
    }

    public static /* synthetic */ int[] B(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static int b(int i, int i2, int i3) {
        return i3 - (Integer.numberOfLeadingZeros(i) * i2);
    }

    public static int c(int i, int i2, int i3, int i4, String str) {
        String strSubstring = str.substring(i, i2);
        g95.l(i3);
        return Integer.parseInt(strSubstring, i4);
    }

    public static b72 d(Object obj) {
        jy0.F(obj);
        return new b72((byte) 4);
    }

    public static b72 e(String str) {
        m75.d(str);
        return new b72((byte) 4);
    }

    public static b27 f(yf4 yf4Var) {
        b27 b27Var = new b27();
        yf4Var.w0(b27Var);
        return b27Var;
    }

    public static fi8 g(long j, pj3 pj3Var) {
        return pj3Var.c(new k02(j));
    }

    public static ClassCastException h(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static Integer i(no4 no4Var, Long l) {
        return Integer.valueOf(no4Var.h(l).intValue());
    }

    public static Object j(qq8 qq8Var, Class cls, t69 t69Var, yf4 yf4Var) {
        Object objB = t69Var.b(qq8Var.b(cls));
        yf4Var.w0(objB);
        return objB;
    }

    public static String k(String str, m34 m34Var, String str2) {
        return str + m34Var + str2;
    }

    public static String l(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder m(String str, d6b d6bVar, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(d6bVar);
        sb.append(str2);
        return sb;
    }

    public static HashMap n(Class cls, rl0 rl0Var) {
        HashMap map = new HashMap();
        map.put(cls, rl0Var);
        return map;
    }

    public static Map o(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static void p(int i, ge4 ge4Var, yf4 yf4Var, boolean z) {
        ge4Var.invoke(yf4Var, Integer.valueOf(i));
        yf4Var.t(z);
    }

    public static void q(int i, String str) {
        c6c.R(str + i);
    }

    public static void r(long j, String str, StringBuilder sb) {
        sb.append((Object) k02.h(j));
        sb.append(str);
    }

    public static void s(yf4 yf4Var, boolean z, boolean z2, boolean z3) {
        yf4Var.t(z);
        yf4Var.t(z2);
        yf4Var.t(z3);
    }

    public static void t(qq8 qq8Var, Class cls, StringBuilder sb, String str, zg5 zg5Var) {
        sb.append(qq8Var.b(cls).m());
        sb.append(str);
        sb.append(qq8Var.b(zg5Var.getClass()).m());
    }

    public static void u(String str, String str2) {
        c6c.R(str + str2);
    }

    public static void v(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    public static void w(StringBuilder sb, int i, String str, String str2, String str3) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static boolean x(t1 t1Var) {
        return t1Var.getJson().getConfiguration().getExceptionsWithDebugInfo();
    }

    public static b72 y(String str) {
        eb6.b(str);
        return new b72((byte) 4);
    }

    public static /* synthetic */ int z(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }
}
