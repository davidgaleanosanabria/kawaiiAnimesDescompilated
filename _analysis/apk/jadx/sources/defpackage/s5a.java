package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s5a extends od7 {
    public static String j0(String str) {
        return cf9.V(new qva(new rj0(str, (byte) 7), new i2a("    ", (byte) 2)), "\n");
    }

    public static String k0(String str) throws IOException {
        int length;
        List listY0 = r5a.Y0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listY0) {
            if (!r5a.U0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(f02.a0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!g95.G(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Integer num = (Integer) e02.D0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listY0.size();
        int size = listY0.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listY0) {
            int i = length + 1;
            if (length < 0) {
                vec.V();
                throw null;
            }
            String str3 = (String) obj2;
            String strJ0 = ((length == 0 || length == size) && r5a.U0(str3)) ? null : r5a.J0(iIntValue, str3);
            if (strJ0 != null) {
                arrayList3.add(strJ0);
            }
            length = i;
        }
        StringBuilder sb = new StringBuilder(length3);
        e02.y0(arrayList3, sb, "\n", null, null, null, 124);
        return sb.toString();
    }

    public static String l0(String str) throws IOException {
        if (r5a.U0("|")) {
            fi3.j("marginPrefix must be non-blank string.");
            return null;
        }
        List listY0 = r5a.Y0(str);
        int length = str.length();
        listY0.size();
        int size = listY0.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listY0) {
            int i2 = i + 1;
            if (i < 0) {
                vec.V();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && r5a.U0(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!g95.G(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 == -1 || !y5a.C0(str2, "|", false, i3)) ? null : str2.substring("|".length() + i3);
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        e02.y0(arrayList, sb, "\n", null, null, null, 124);
        return sb.toString();
    }
}
