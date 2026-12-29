package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zac implements Iterable, oac {
    public final String D;

    public zac(String str) {
        if (str != null) {
            this.D = str;
        } else {
            fi3.j("StringValue cannot be null.");
            throw null;
        }
    }

    @Override // defpackage.oac
    public final Iterator e() {
        return new uac(this, (byte) 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zac) {
            return this.D.equals(((zac) obj).D);
        }
        return false;
    }

    @Override // defpackage.oac
    public final Boolean f() {
        return Boolean.valueOf(!this.D.isEmpty());
    }

    @Override // defpackage.oac
    public final String h() {
        return this.D;
    }

    public final int hashCode() {
        return this.D.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new uac(this, (byte) 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x02e3 A[PHI: r8
  0x02e3: PHI (r8v6 boolean) = (r8v12 boolean), (r8v13 boolean), (r8v16 boolean) binds: [B:99:0x02cf, B:100:0x02d1, B:102:0x02e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oac
    public final oac n(String str, rh0 rh0Var, ArrayList arrayList) {
        String str2;
        int i;
        int i2;
        int i3;
        rh0 rh0Var2;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                fi3.j(str.concat(" is not a String function"));
                return null;
            }
        }
        int iHashCode = str.hashCode();
        String strH = "undefined";
        String str3 = this.D;
        z = false;
        boolean z = false;
        switch (iHashCode) {
            case -1789698943:
                if (str.equals("hasOwnProperty")) {
                    mic.a(1, "hasOwnProperty", arrayList);
                    oac oacVarJ = ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(0));
                    boolean zEquals = "length".equals(oacVarJ.h());
                    v5c v5cVar = oac.z;
                    if (zEquals) {
                        return v5cVar;
                    }
                    double dDoubleValue = oacVarJ.q().doubleValue();
                    return (dDoubleValue != Math.floor(dDoubleValue) || (i = (int) dDoubleValue) < 0 || i >= str3.length()) ? oac.A : v5cVar;
                }
                fi3.j("Command not supported");
                return null;
            case -1776922004:
                if (str.equals("toString")) {
                    mic.a(0, "toString", arrayList);
                    return this;
                }
                fi3.j("Command not supported");
                return null;
            case -1464939364:
                if (str.equals("toLocaleLowerCase")) {
                    mic.a(0, "toLocaleLowerCase", arrayList);
                    return new zac(str3.toLowerCase());
                }
                fi3.j("Command not supported");
                return null;
            case -1361633751:
                if (str.equals("charAt")) {
                    mic.c(1, "charAt", arrayList);
                    int iH = arrayList.isEmpty() ? 0 : (int) mic.h(((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(0)).q().doubleValue());
                    return (iH < 0 || iH >= str3.length()) ? oac.B : new zac(String.valueOf(str3.charAt(iH)));
                }
                fi3.j("Command not supported");
                return null;
            case -1354795244:
                if (str.equals("concat")) {
                    if (!arrayList.isEmpty()) {
                        StringBuilder sb = new StringBuilder(str3);
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            sb.append(((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(i4)).h());
                        }
                        return new zac(sb.toString());
                    }
                    return this;
                }
                fi3.j("Command not supported");
                return null;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    mic.a(0, "toLowerCase", arrayList);
                    return new zac(str3.toLowerCase(Locale.ENGLISH));
                }
                fi3.j("Command not supported");
                return null;
            case -906336856:
                if (str.equals("search")) {
                    mic.c(1, "search", arrayList);
                    Matcher matcher = Pattern.compile(arrayList.isEmpty() ? "undefined" : ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(0)).h()).matcher(str3);
                    return matcher.find() ? new y6c(Double.valueOf(matcher.start())) : new y6c(Double.valueOf(-1.0d));
                }
                fi3.j("Command not supported");
                return null;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    mic.a(0, "toLocaleUpperCase", arrayList);
                    return new zac(str3.toUpperCase());
                }
                fi3.j("Command not supported");
                return null;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    mic.c(2, "lastIndexOf", arrayList);
                    String strH2 = arrayList.size() > 0 ? ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(0)).h() : "undefined";
                    double dDoubleValue2 = arrayList.size() < 2 ? Double.NaN : ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(1)).q().doubleValue();
                    return new y6c(Double.valueOf(str3.lastIndexOf(strH2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : mic.h(dDoubleValue2)))));
                }
                fi3.j("Command not supported");
                return null;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    mic.a(0, "toUpperCase", arrayList);
                    return new zac(str3.toUpperCase(Locale.ENGLISH));
                }
                fi3.j("Command not supported");
                return null;
            case 3568674:
                if (str.equals(str2)) {
                    mic.a(0, "toUpperCase", arrayList);
                    return new zac(str3.trim());
                }
                fi3.j("Command not supported");
                return null;
            case 103668165:
                if (str.equals("match")) {
                    mic.c(1, "match", arrayList);
                    Matcher matcher2 = Pattern.compile(arrayList.size() <= 0 ? "" : ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(0)).h()).matcher(str3);
                    return matcher2.find() ? new f5c(Arrays.asList(new zac(matcher2.group()))) : oac.v;
                }
                fi3.j("Command not supported");
                return null;
            case 109526418:
                if (str.equals("slice")) {
                    mic.c(2, "slice", arrayList);
                    double dH = mic.h(!arrayList.isEmpty() ? ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(0)).q().doubleValue() : 0.0d);
                    double dMax = dH < 0.0d ? Math.max(((double) str3.length()) + dH, 0.0d) : Math.min(dH, str3.length());
                    double dH2 = mic.h(arrayList.size() > 1 ? ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(1)).q().doubleValue() : str3.length());
                    int i5 = (int) dMax;
                    return new zac(str3.substring(i5, Math.max(0, ((int) (dH2 < 0.0d ? Math.max(((double) str3.length()) + dH2, 0.0d) : Math.min(dH2, str3.length()))) - i5) + i5));
                }
                fi3.j("Command not supported");
                return null;
            case 109648666:
                if (str.equals("split")) {
                    mic.c(2, "split", arrayList);
                    if (str3.length() == 0) {
                        return new f5c(Arrays.asList(this));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList.isEmpty()) {
                        arrayList2.add(this);
                    } else {
                        String strH3 = ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(0)).h();
                        long jG = arrayList.size() > 1 ? ((long) mic.g(((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(1)).q().doubleValue())) & 4294967295L : 2147483647L;
                        if (jG == 0) {
                            return new f5c();
                        }
                        String[] strArrSplit = str3.split(Pattern.quote(strH3), ((int) jG) + 1);
                        int length = strArrSplit.length;
                        if (!strH3.isEmpty() || length <= 0) {
                            i2 = length;
                            i3 = z;
                        } else {
                            boolean zIsEmpty = strArrSplit[0].isEmpty();
                            i2 = length - 1;
                            i3 = zIsEmpty;
                            z = zIsEmpty;
                            if (!strArrSplit[i2].isEmpty()) {
                                i2 = length;
                                i3 = z;
                            }
                        }
                        if (length > jG) {
                            i2--;
                        }
                        while (i3 < i2) {
                            arrayList2.add(new zac(strArrSplit[i3]));
                            i3++;
                        }
                    }
                    return new f5c(arrayList2);
                }
                fi3.j("Command not supported");
                return null;
            case 530542161:
                if (str.equals("substring")) {
                    mic.c(2, "substring", arrayList);
                    int iH2 = !arrayList.isEmpty() ? (int) mic.h(((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(0)).q().doubleValue()) : 0;
                    int iH3 = arrayList.size() > 1 ? (int) mic.h(((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(1)).q().doubleValue()) : str3.length();
                    int iMin = Math.min(Math.max(iH2, 0), str3.length());
                    int iMin2 = Math.min(Math.max(iH3, 0), str3.length());
                    return new zac(str3.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                }
                fi3.j("Command not supported");
                return null;
            case 1094496948:
                if (str.equals("replace")) {
                    mic.c(2, "replace", arrayList);
                    boolean zIsEmpty2 = arrayList.isEmpty();
                    oac oacVarA = oac.u;
                    if (!zIsEmpty2) {
                        strH = ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(0)).h();
                        if (arrayList.size() > 1) {
                            oacVarA = ((f8b) rh0Var.F).j(rh0Var, (oac) arrayList.get(1));
                        }
                    }
                    String str4 = strH;
                    int iIndexOf = str3.indexOf(str4);
                    if (iIndexOf >= 0) {
                        if (oacVarA instanceof q7c) {
                            oacVarA = ((q7c) oacVarA).a(rh0Var, Arrays.asList(new zac(str4), new y6c(Double.valueOf(iIndexOf)), this));
                        }
                        String strSubstring = str3.substring(0, iIndexOf);
                        String strH4 = oacVarA.h();
                        String strSubstring2 = str3.substring(str4.length() + iIndexOf);
                        return new zac(ll7.q(new StringBuilder(strSubstring.length() + String.valueOf(strH4).length() + strSubstring2.length()), strSubstring, strH4, strSubstring2));
                    }
                    return this;
                }
                fi3.j("Command not supported");
                return null;
            case 1943291465:
                if (str.equals("indexOf")) {
                    mic.c(2, "indexOf", arrayList);
                    if (arrayList.size() <= 0) {
                        rh0Var2 = rh0Var;
                    } else {
                        rh0Var2 = rh0Var;
                        strH = ((f8b) rh0Var2.F).j(rh0Var2, (oac) arrayList.get(0)).h();
                    }
                    return new y6c(Double.valueOf(str3.indexOf(strH, (int) mic.h(arrayList.size() < 2 ? 0.0d : ((f8b) rh0Var2.F).j(rh0Var2, (oac) arrayList.get(1)).q().doubleValue()))));
                }
                fi3.j("Command not supported");
                return null;
            default:
                fi3.j("Command not supported");
                return null;
        }
    }

    @Override // defpackage.oac
    public final Double q() {
        String str = this.D;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final String toString() {
        String str = this.D;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append(s1.STRING);
        sb.append(str);
        sb.append(s1.STRING);
        return sb.toString();
    }

    @Override // defpackage.oac
    public final oac w() {
        return new zac(this.D);
    }
}
