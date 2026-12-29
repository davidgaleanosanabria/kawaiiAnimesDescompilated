package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ll7 {
    public static final boolean a(int i) {
        return !coa.a();
    }

    public static final boolean b(int i) {
        Boolean bool;
        if (coa.a()) {
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
            } catch (Exception unused) {
                coa.a.info("Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ byte c(int i) {
        if (i == 1) {
            return (byte) 0;
        }
        if (i == 2) {
            return (byte) 1;
        }
        if (i == 3) {
            return (byte) 2;
        }
        if (i == 4) {
            return (byte) 3;
        }
        throw null;
    }

    public static /* synthetic */ boolean d(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
            case 5:
                return true;
            case 6:
                return false;
            default:
                throw null;
        }
    }

    public static int e(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int f(xla xlaVar, int i, int i2) {
        return (xlaVar.hashCode() + i) * i2;
    }

    public static int g(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    public static fj7 h(float f, float f2) {
        fj7 fj7Var = new fj7((byte) 1);
        fj7Var.v(f, f2);
        return fj7Var;
    }

    public static String i(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String j(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String k(qq8 qq8Var, Class cls, StringBuilder sb) {
        sb.append(qq8Var.b(cls));
        return sb.toString();
    }

    public static String l(Object obj, String str) {
        return str + obj;
    }

    public static String m(String str, char c, String str2) {
        return str + c + str2;
    }

    public static String n(String str, String str2) {
        return str + str2;
    }

    public static String o(String str, String str2, char c) {
        return str + str2 + c;
    }

    public static String p(String str, StringBuilder sb, boolean z) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static StringBuilder r(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static void s(int i, ge4 ge4Var, yf4 yf4Var, boolean z, boolean z2) {
        ge4Var.invoke(yf4Var, Integer.valueOf(i));
        yf4Var.t(z);
        yf4Var.t(z2);
    }

    public static void t(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static void u(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }

    public static boolean v(String str, String str2, String str3, boolean z) {
        str.getClass();
        return y5a.v0(r5a.y1(str2).toString(), str3, z);
    }

    public static String w(String str, String str2) {
        return str + str2;
    }

    public static /* synthetic */ String x(int i) {
        if (i == 1) {
            return "BOOL";
        }
        if (i == 2) {
            return "INT";
        }
        if (i == 3) {
            return "FLOAT";
        }
        if (i != 4) {
            return i != 5 ? s1.NULL : "BYTES";
        }
        return "STRING";
    }
}
