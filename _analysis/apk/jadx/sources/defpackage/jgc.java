package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jgc {
    public static final jgc c = new jgc(100);
    public static final k45 d;
    public final EnumMap a;
    public final int b;

    static {
        j45 j45Var = new j45(4);
        for (igc igcVar : igc.values()) {
            j45Var.b(igcVar.D);
        }
        d = j45Var.g();
    }

    public jgc(int i) {
        EnumMap enumMap = new EnumMap(igc.class);
        this.a = enumMap;
        igc igcVar = igc.E;
        ggc ggcVar = ggc.E;
        enumMap.put(igcVar, ggcVar);
        enumMap.put(igc.F, ggcVar);
        this.b = i;
    }

    public static String a(int i) {
        if (i == -30) {
            return "TCF";
        }
        if (i == -20) {
            return "API";
        }
        if (i == -10) {
            return "MANIFEST";
        }
        if (i == 0) {
            return "1P_API";
        }
        if (i == 30) {
            return "1P_INIT";
        }
        if (i != 90) {
            return i != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public static jgc b(int i, Bundle bundle) {
        if (bundle == null) {
            return new jgc(i);
        }
        EnumMap enumMap = new EnumMap(igc.class);
        for (igc igcVar : hgc.STORAGE.D) {
            enumMap.put(igcVar, d(bundle.getString(igcVar.D)));
        }
        return new jgc(enumMap, i);
    }

    public static jgc c(int i, String str) {
        EnumMap enumMap = new EnumMap(igc.class);
        igc[] igcVarArr = hgc.STORAGE.D;
        for (int i2 = 0; i2 < igcVarArr.length; i2++) {
            String str2 = str == null ? "" : str;
            igc igcVar = igcVarArr[i2];
            int i3 = i2 + 2;
            if (i3 < str2.length()) {
                enumMap.put(igcVar, e(str2.charAt(i3)));
            } else {
                enumMap.put(igcVar, ggc.E);
            }
        }
        return new jgc(enumMap, i);
    }

    public static ggc d(String str) {
        ggc ggcVar = ggc.E;
        if (str == null) {
            return ggcVar;
        }
        if (str.equals("granted")) {
            return ggc.H;
        }
        return str.equals("denied") ? ggc.G : ggcVar;
    }

    public static ggc e(char c2) {
        if (c2 == '+') {
            return ggc.F;
        }
        if (c2 != '0') {
            return c2 != '1' ? ggc.E : ggc.H;
        }
        return ggc.G;
    }

    public static char h(ggc ggcVar) {
        if (ggcVar == null) {
            return '-';
        }
        int iOrdinal = ggcVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal == 3 ? '1' : '-';
        }
        return '0';
    }

    public static boolean l(int i, int i2) {
        int i3 = -30;
        if (i == -20) {
            if (i2 == -30) {
                return true;
            }
            i = -20;
        }
        if (i != -30) {
            i3 = i;
        } else if (i2 == -20) {
            return true;
        }
        return i3 == i2 || i < i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jgc) {
            jgc jgcVar = (jgc) obj;
            for (igc igcVar : hgc.STORAGE.D) {
                if (this.a.get(igcVar) == jgcVar.a.get(igcVar)) {
                }
            }
            if (this.b == jgcVar.b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public final String f() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (igc igcVar : hgc.STORAGE.D) {
            ggc ggcVar = (ggc) this.a.get(igcVar);
            char c2 = '-';
            if (ggcVar != null && (iOrdinal = ggcVar.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c2 = '1';
                } else if (iOrdinal == 2) {
                    c2 = '0';
                } else if (iOrdinal == 3) {
                    c2 = '1';
                }
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    public final String g() {
        StringBuilder sb = new StringBuilder("G1");
        for (igc igcVar : hgc.STORAGE.D) {
            sb.append(h((ggc) this.a.get(igcVar)));
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.a.values().iterator();
        int iHashCode = this.b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((ggc) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(igc igcVar) {
        return ((ggc) this.a.get(igcVar)) != ggc.G;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    public final jgc j(jgc jgcVar) {
        EnumMap enumMap = new EnumMap(igc.class);
        for (igc igcVar : hgc.STORAGE.D) {
            ggc ggcVar = (ggc) this.a.get(igcVar);
            ggc ggcVar2 = (ggc) jgcVar.a.get(igcVar);
            if (ggcVar == null) {
                ggcVar = ggcVar2;
            } else if (ggcVar2 != null) {
                ggc ggcVar3 = ggc.E;
                if (ggcVar == ggcVar3) {
                    ggcVar = ggcVar2;
                } else if (ggcVar2 != ggcVar3) {
                    ggc ggcVar4 = ggc.F;
                    if (ggcVar == ggcVar4) {
                        ggcVar = ggcVar2;
                    } else if (ggcVar2 != ggcVar4) {
                        ggc ggcVar5 = ggc.G;
                        ggcVar = (ggcVar == ggcVar5 || ggcVar2 == ggcVar5) ? ggcVar5 : ggc.H;
                    }
                }
            }
            if (ggcVar != null) {
                enumMap.put(igcVar, ggcVar);
            }
        }
        return new jgc(enumMap, 100);
    }

    public final jgc k(jgc jgcVar) {
        EnumMap enumMap = new EnumMap(igc.class);
        for (igc igcVar : hgc.STORAGE.D) {
            ggc ggcVar = (ggc) this.a.get(igcVar);
            if (ggcVar == ggc.E) {
                ggcVar = (ggc) jgcVar.a.get(igcVar);
            }
            if (ggcVar != null) {
                enumMap.put(igcVar, ggcVar);
            }
        }
        return new jgc(enumMap, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(a(this.b));
        for (igc igcVar : hgc.STORAGE.D) {
            sb.append(s1.COMMA);
            sb.append(igcVar.D);
            sb.append('=');
            ggc ggcVar = (ggc) this.a.get(igcVar);
            if (ggcVar == null) {
                ggcVar = ggc.E;
            }
            sb.append(ggcVar);
        }
        return sb.toString();
    }

    public jgc(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(igc.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i;
    }
}
