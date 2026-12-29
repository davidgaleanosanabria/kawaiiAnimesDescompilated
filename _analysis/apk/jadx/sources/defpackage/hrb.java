package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hrb {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final yp7 a = new yp7();
    public final StringBuilder b = new StringBuilder();

    public static String a(yp7 yp7Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = yp7Var.b;
        int i2 = yp7Var.c;
        while (i < i2 && !z) {
            char c2 = (char) yp7Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        yp7Var.N(i - yp7Var.b);
        return sb.toString();
    }

    public static String b(yp7 yp7Var, StringBuilder sb) {
        c(yp7Var);
        if (yp7Var.a() == 0) {
            return null;
        }
        String strA = a(yp7Var, sb);
        return !strA.isEmpty() ? strA : String.valueOf((char) yp7Var.z());
    }

    public static void c(yp7 yp7Var) {
        while (true) {
            for (boolean z = true; yp7Var.a() > 0 && z; z = false) {
                int i = yp7Var.b;
                byte[] bArr = yp7Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    yp7Var.N(1);
                } else {
                    int i2 = yp7Var.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            yp7Var.N(i2 - yp7Var.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
