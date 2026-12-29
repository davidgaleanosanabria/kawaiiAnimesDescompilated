package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class dl4 {
    public static /* synthetic */ boolean a(int i) {
        if (i == 1 || i == 2) {
            return false;
        }
        if (i == 3 || i == 4) {
            return true;
        }
        throw null;
    }

    public static int b(int i, int i2, int i3) {
        return tz1.h(i) + i2 + i3;
    }

    public static int c(int i, int i2, int i3, int i4) {
        return tz1.i(i) + i2 + i3 + i4;
    }

    public static int d(int i, long j, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static b72 e(String str) {
        p75.b(str);
        return new b72((byte) 4);
    }

    public static ClassCastException f(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String g(int i, String str) {
        return str + i;
    }

    public static String h(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String i(long j, String str) {
        return str + j;
    }

    public static String j(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String k(zg5 zg5Var, int i, int i2, Object obj) {
        return ih5.minify$default(zg5Var.toString(), i, i2, obj).toString();
    }

    public static String l(Class cls, StringBuilder sb) {
        sb.append(cls.getCanonicalName());
        return sb.toString();
    }

    public static String m(String str, int i, String str2, int i2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String o(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String p(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String q(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder r(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder s(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder t(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void u(jr6 jr6Var, long j) {
        jr6Var.t().p();
        jr6Var.M(j);
    }

    public static int v(int i, int i2, int i3, int i4) {
        return vz1.d(i) + i2 + i3 + i4;
    }

    public static int w(int i, int i2, int i3, int i4) {
        return a30.h(i) + i2 + i3 + i4;
    }

    public static int x(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }
}
