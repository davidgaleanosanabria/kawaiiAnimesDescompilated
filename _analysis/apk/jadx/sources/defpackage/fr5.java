package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fr5 {
    public final HashMap a = new HashMap();
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public fr5(int i) {
        this.b = i;
    }

    public static String a(int i, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i) {
                return str.substring(0, i);
            }
        }
        return str;
    }

    public final synchronized boolean b(String str, String str2) {
        boolean zEquals;
        String strA = a(this.b, str);
        if (this.a.size() >= 64 && !this.a.containsKey(strA)) {
            return false;
        }
        String strA2 = a(this.b, str2);
        String str3 = (String) this.a.get(strA);
        String str4 = e62.a;
        if (str3 == null) {
            zEquals = strA2 == null;
        } else {
            zEquals = str3.equals(strA2);
        }
        if (zEquals) {
            return false;
        }
        HashMap map = this.a;
        if (str2 == null) {
            strA2 = "";
        }
        map.put(strA, strA2);
        return true;
    }

    public final synchronized void c(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            String strA = a(this.b, str);
            if (this.a.size() < 64 || this.a.containsKey(strA)) {
                String str2 = (String) entry.getValue();
                this.a.put(strA, str2 == null ? "" : a(this.b, str2));
            }
        }
    }
}
