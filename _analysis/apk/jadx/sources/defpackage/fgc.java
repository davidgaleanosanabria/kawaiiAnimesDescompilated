package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fgc {
    public static final fgc f = new fgc((Boolean) null, 100, (Boolean) null, (String) null);
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap e;

    public fgc(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(igc.class);
        this.e = enumMap;
        jgc jgcVar = jgc.c;
        enumMap.put(igc.G, bool == null ? ggc.E : bool.booleanValue() ? ggc.H : ggc.G);
        this.a = i;
        this.b = e();
        this.c = bool2;
        this.d = str;
    }

    public static fgc b(String str) {
        if (str == null || str.length() <= 0) {
            return f;
        }
        String[] strArrSplit = str.split(":");
        int i = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(igc.class);
        igc[] igcVarArr = hgc.DMA.D;
        int length = igcVarArr.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            enumMap.put(igcVarArr[i3], jgc.e(strArrSplit[i2].charAt(0)));
            i3++;
            i2++;
        }
        return new fgc(enumMap, i, (Boolean) null, (String) null);
    }

    public static fgc c(int i, Bundle bundle) {
        if (bundle == null) {
            return new fgc((Boolean) null, i, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(igc.class);
        for (igc igcVar : hgc.DMA.D) {
            enumMap.put(igcVar, jgc.d(bundle.getString(igcVar.D)));
        }
        return new fgc(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static Boolean d(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int iOrdinal = jgc.d(bundle.getString("ad_personalization")).ordinal();
        if (iOrdinal == 2) {
            return Boolean.FALSE;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    public final ggc a() {
        ggc ggcVar = (ggc) this.e.get(igc.G);
        return ggcVar == null ? ggc.E : ggcVar;
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        for (igc igcVar : hgc.DMA.D) {
            sb.append(s1.COLON);
            sb.append(jgc.h((ggc) this.e.get(igcVar)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fgc)) {
            return false;
        }
        fgc fgcVar = (fgc) obj;
        if (this.b.equalsIgnoreCase(fgcVar.b) && Objects.equals(this.c, fgcVar.c)) {
            return Objects.equals(this.d, fgcVar.d);
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Boolean bool = this.c;
        if (bool == null) {
            i = 3;
        } else {
            i = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.b.hashCode() + (i * 29);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(jgc.a(this.a));
        for (igc igcVar : hgc.DMA.D) {
            sb.append(s1.COMMA);
            sb.append(igcVar.D);
            sb.append('=');
            ggc ggcVar = (ggc) this.e.get(igcVar);
            if (ggcVar == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = ggcVar.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public fgc(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(igc.class);
        this.e = enumMap2;
        enumMap2.putAll(enumMap);
        this.a = i;
        this.b = e();
        this.c = bool;
        this.d = str;
    }
}
