package defpackage;

import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jh4 implements Comparator {
    public final /* synthetic */ byte D;

    public /* synthetic */ jh4(byte b) {
        this.D = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                return Integer.valueOf(((kh4) obj2).b).compareTo(Integer.valueOf(((kh4) obj).b));
            case 1:
                return Long.valueOf(((n60) obj2).r).compareTo(Long.valueOf(((n60) obj).r));
            case 2:
                return qh0.p((Comparable) ((no7) obj2).E, (Comparable) ((no7) obj).E);
            case 3:
                return Integer.valueOf(((a80) obj2).a).compareTo(Integer.valueOf(((a80) obj).a));
            case 4:
                ((sw4) obj2).getClass();
                Double dValueOf = Double.valueOf(1.0d);
                ((sw4) obj).getClass();
                return dValueOf.compareTo(dValueOf);
            case 5:
                Charset charset = (Charset) obj;
                charset.getClass();
                String strName = charset.name();
                strName.getClass();
                Charset charset2 = (Charset) obj2;
                charset2.getClass();
                String strName2 = charset2.name();
                strName2.getClass();
                return strName.compareTo(strName2);
            case 6:
                return qh0.p((Float) ((no7) obj2).E, (Float) ((no7) obj).E);
            case 7:
                return qh0.p(((Method) obj).getName(), ((Method) obj2).getName());
            case 8:
                zq8 zq8Var = km5.D;
                Integer numB = m33.b((l33) obj, (l33) obj2);
                if (numB != null) {
                    return numB.intValue();
                }
                return 0;
            case 9:
                return qh0.p((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
            case 10:
                String str = ((pg9) obj).b;
                str.getClass();
                Boolean boolValueOf = Boolean.valueOf(y5a.v0(r5a.y1(str).toString(), "Gamma", true));
                String str2 = ((pg9) obj2).b;
                str2.getClass();
                return boolValueOf.compareTo(Boolean.valueOf(y5a.v0(r5a.y1(str2).toString(), "Gamma", true)));
            case 11:
                String str3 = ((pg9) obj).b;
                str3.getClass();
                Boolean boolValueOf2 = Boolean.valueOf(y5a.v0(r5a.y1(str3).toString(), "Gamma", true));
                String str4 = ((pg9) obj2).b;
                str4.getClass();
                return boolValueOf2.compareTo(Boolean.valueOf(y5a.v0(r5a.y1(str4).toString(), "Gamma", true)));
            case 12:
                String str5 = ((dv8) obj).a;
                str5.getClass();
                Boolean boolValueOf3 = Boolean.valueOf(y5a.v0(r5a.y1(str5).toString(), "Gamma", true));
                String str6 = ((dv8) obj2).a;
                str6.getClass();
                return boolValueOf3.compareTo(Boolean.valueOf(y5a.v0(r5a.y1(str6).toString(), "Gamma", true)));
            case 13:
                ((ax5) obj2).getClass();
                Integer num = 1;
                ((ax5) obj).getClass();
                return num.compareTo(num);
            case 14:
                throw hb6.h(obj2);
            case 15:
                return Long.valueOf(((yp9) obj).I).compareTo(Long.valueOf(((yp9) obj2).I));
            case 16:
                return Integer.valueOf(((u03) obj).D).compareTo(Integer.valueOf(((u03) obj2).D));
            case 17:
                return Integer.valueOf(((u03) obj2).D).compareTo(Integer.valueOf(((u03) obj).D));
            case 18:
                return Integer.valueOf(((vv8) obj).c).compareTo(Integer.valueOf(((vv8) obj2).c));
            case 19:
                return qh0.p(((cyb) obj).a, ((cyb) obj2).a);
            case 20:
                int iA = oib.a(obj);
                int iA2 = oib.a(obj2);
                if (iA != iA2) {
                    if (iA == 0 || iA2 == 0) {
                        throw null;
                    }
                    return iA - iA2;
                }
                int iZ = hb6.z(iA);
                if (iZ == 0) {
                    return ((Boolean) obj).compareTo((Boolean) obj2);
                }
                if (iZ == 1) {
                    return ((String) obj).compareTo((String) obj2);
                }
                if (iZ == 2) {
                    return ((Long) obj).compareTo((Long) obj2);
                }
                if (iZ == 3) {
                    return ((Double) obj).compareTo((Double) obj2);
                }
                throw null;
            default:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
        }
    }
}
