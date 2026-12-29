package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yo0 {
    public static final zq8 a = new zq8("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public static String a(String str, boolean z) {
        str.getClass();
        if (r5a.U0(str) && z) {
            return "Ingresa tu correo electrónico";
        }
        if (r5a.U0(str) || c(str)) {
            return null;
        }
        return "Ingresa un correo válido (ejemplo@correo.com)";
    }

    public static boolean b(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return !r5a.U0(str) && c(str2) && d(str3);
    }

    public static boolean c(String str) {
        str.getClass();
        return a.f(r5a.y1(str).toString());
    }

    public static boolean d(String str) {
        str.getClass();
        return str.length() >= 7;
    }

    public static String e(String str, boolean z) {
        str.getClass();
        if (r5a.U0(str) && z) {
            return "Ingresa tu contraseña";
        }
        if (str.length() <= 0 || d(str)) {
            return null;
        }
        return "La contraseña debe tener al menos 7 caracteres";
    }
}
