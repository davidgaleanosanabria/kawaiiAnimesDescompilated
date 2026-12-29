package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r5a extends y5a {
    public static String A1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static boolean G0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (R0(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (P0(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean H0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return Q0(charSequence, c, 0, 2) >= 0;
    }

    public static String J0(int i, String str) {
        str.getClass();
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static String K0(int i, String str) {
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return x1(length, str);
    }

    public static boolean L0(CharSequence charSequence, char c) {
        return charSequence.length() > 0 && g95.u(charSequence.charAt(charSequence.length() - 1), c, false);
    }

    public static boolean M0(CharSequence charSequence, String str) {
        return charSequence instanceof String ? y5a.t0((String) charSequence, str, false) : b1(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static int N0(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static final int O0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? P0(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int P0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        fa5 fa5Var;
        if (z2) {
            int iN0 = N0(charSequence);
            if (i > iN0) {
                i = iN0;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            fa5Var = new fa5(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            fa5Var = new ha5(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = fa5Var.F;
        int i4 = fa5Var.E;
        int i5 = fa5Var.D;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                int i6 = i5;
                while (true) {
                    CharSequence charSequence3 = charSequence2;
                    boolean z5 = z4;
                    CharSequence charSequence4 = charSequence;
                    if (b1(charSequence3, 0, charSequence4, i6, charSequence2.length(), z5)) {
                        return i6;
                    }
                    if (i6 != i4) {
                        i6 += i3;
                        charSequence2 = charSequence3;
                        charSequence = charSequence4;
                        z4 = z5;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i7 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (y5a.x0(0, i7, str.length(), str, z6, (String) charSequence)) {
                    return i7;
                }
                if (i7 != i4) {
                    i7 += i3;
                    z = z6;
                }
            }
        }
        return -1;
    }

    public static int Q0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? S0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int R0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return O0(charSequence, str, i, z);
    }

    public static final int S0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(oj0.x0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (g95.u(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static /* synthetic */ int T0(CharSequence charSequence, char[] cArr, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return S0(charSequence, cArr, i, false);
    }

    public static boolean U0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!g95.G(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char V0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        nb9.i("Char sequence is empty.");
        return (char) 0;
    }

    public static int W0(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = N0(charSequence);
        }
        int i3 = i;
        charSequence.getClass();
        str.getClass();
        return !(charSequence instanceof String) ? P0(charSequence, str, i3, 0, false, true) : ((String) charSequence).lastIndexOf(str, i3);
    }

    public static int X0(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = str.length() - 1;
        }
        return str.lastIndexOf(c, i);
    }

    public static List Y0(CharSequence charSequence) {
        da6 da6Var = new da6(charSequence);
        if (!da6Var.hasNext()) {
            return im3.D;
        }
        Object next = da6Var.next();
        if (!da6Var.hasNext()) {
            return vec.G(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (da6Var.hasNext()) {
            arrayList.add(da6Var.next());
        }
        return arrayList;
    }

    public static String Z0(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            fi3.j(dl4.h(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static o03 a1(CharSequence charSequence, String[] strArr, int i) {
        g1(i);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        return new o03(charSequence, i, new ig0(listAsList, (byte) 2));
    }

    public static final boolean b1(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!g95.u(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String c1(CharSequence charSequence, String str) {
        str.getClass();
        return l1(str, charSequence, false) ? str.substring(charSequence.length()) : str;
    }

    public static String d1(String str, String str2) {
        str.getClass();
        return M0(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static String e1(String str, String str2, String str3) {
        str.getClass();
        return (str.length() >= str3.length() + str2.length() && l1(str, str2, false) && M0(str, str3)) ? str.substring(str2.length(), str.length() - str3.length()) : str;
    }

    public static StringBuilder f1(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < i) {
            fi3.m(dl4.m("End index (", i2, ") is less than start index (", i, ")."));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static final void g1(int i) {
        if (i >= 0) {
            return;
        }
        nb9.g(dl4.g(i, "Limit must be non-negative, but was "));
    }

    public static final List h1(String str, CharSequence charSequence, int i) {
        g1(i);
        int iO0 = O0(charSequence, str, 0, false);
        if (iO0 == -1 || i == 1) {
            return vec.G(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iO0).toString());
            length = str.length() + iO0;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iO0 = O0(charSequence, str, length, false);
        } while (iO0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List i1(CharSequence charSequence, char[] cArr) {
        charSequence.getClass();
        byte b = 1;
        if (cArr.length == 1) {
            return h1(String.valueOf(cArr[0]), charSequence, 0);
        }
        g1(0);
        o03 o03Var = new o03(charSequence, 0, new gw9(cArr, b));
        ArrayList arrayList = new ArrayList(f02.a0(new qj0(o03Var, (byte) 2), 10));
        Iterator it = o03Var.iterator();
        while (it.hasNext()) {
            arrayList.add(n1(charSequence, (ha5) it.next()));
        }
        return arrayList;
    }

    public static List j1(CharSequence charSequence, String[] strArr, int i) {
        byte b = 2;
        int i2 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() > 0) {
                return h1(str, charSequence, i2);
            }
        }
        o03 o03VarA1 = a1(charSequence, strArr, i2);
        ArrayList arrayList = new ArrayList(f02.a0(new qj0(o03VarA1, b), 10));
        Iterator it = o03VarA1.iterator();
        while (it.hasNext()) {
            arrayList.add(n1(charSequence, (ha5) it.next()));
        }
        return arrayList;
    }

    public static qva k1(CharSequence charSequence, String[] strArr) {
        charSequence.getClass();
        return new qva(a1(charSequence, strArr, 0), new z5a(charSequence, (byte) 0));
    }

    public static boolean l1(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? y5a.B0((String) charSequence, (String) charSequence2, false) : b1(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static boolean m1(String str, char c) {
        str.getClass();
        return str.length() > 0 && g95.u(str.charAt(0), c, false);
    }

    public static final String n1(CharSequence charSequence, ha5 ha5Var) {
        charSequence.getClass();
        ha5Var.getClass();
        return charSequence.subSequence(ha5Var.D, ha5Var.E + 1).toString();
    }

    public static String o1(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iQ0 = Q0(str, c, 0, 6);
        return iQ0 == -1 ? str2 : str.substring(iQ0 + 1, str.length());
    }

    public static String p1(String str, String str2) {
        str.getClass();
        str2.getClass();
        str.getClass();
        int iR0 = R0(str, str2, 0, false, 6);
        return iR0 == -1 ? str : str.substring(str2.length() + iR0, str.length());
    }

    public static String q1(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iX0 = X0(str, c, 0, 6);
        return iX0 == -1 ? str2 : str.substring(iX0 + 1, str.length());
    }

    public static String r1(String str, String str2) {
        str.getClass();
        str.getClass();
        int iW0 = W0(str, str2, 0, 6);
        return iW0 == -1 ? str : str.substring(str2.length() + iW0, str.length());
    }

    public static String s1(String str, char c) {
        str.getClass();
        str.getClass();
        int iQ0 = Q0(str, c, 0, 6);
        return iQ0 == -1 ? str : str.substring(0, iQ0);
    }

    public static String t1(String str, String str2) {
        str.getClass();
        str.getClass();
        int iR0 = R0(str, str2, 0, false, 6);
        return iR0 == -1 ? str : str.substring(0, iR0);
    }

    public static String u1(String str) {
        int iW0 = W0(str, "?", 0, 6);
        return iW0 == -1 ? str : str.substring(0, iW0);
    }

    public static String v1(String str, char c) {
        str.getClass();
        str.getClass();
        int iX0 = X0(str, c, 0, 6);
        return iX0 == -1 ? str : str.substring(0, iX0);
    }

    public static CharSequence w1(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }

    public static String x1(int i, String str) {
        str.getClass();
        if (i < 0) {
            nb9.g(dl4.h(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static CharSequence y1(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zG = g95.G(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zG) {
                    break;
                }
                length--;
            } else if (zG) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String z1(String str, char... cArr) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            char cCharAt = str.charAt(!z ? i : length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            boolean z2 = i2 >= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }
}
