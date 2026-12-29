package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pa7 {
    public static final SparseArray D;
    public static final /* synthetic */ pa7[] E;

    /* JADX INFO: Fake field, exist only in values array */
    pa7 EF1;

    static {
        pa7 pa7Var = new pa7("MOBILE", 0);
        pa7 pa7Var2 = new pa7("WIFI", 1);
        pa7 pa7Var3 = new pa7("MOBILE_MMS", 2);
        pa7 pa7Var4 = new pa7("MOBILE_SUPL", 3);
        pa7 pa7Var5 = new pa7("MOBILE_DUN", 4);
        pa7 pa7Var6 = new pa7("MOBILE_HIPRI", 5);
        pa7 pa7Var7 = new pa7("WIMAX", 6);
        pa7 pa7Var8 = new pa7("BLUETOOTH", 7);
        pa7 pa7Var9 = new pa7("DUMMY", 8);
        pa7 pa7Var10 = new pa7("ETHERNET", 9);
        pa7 pa7Var11 = new pa7("MOBILE_FOTA", 10);
        pa7 pa7Var12 = new pa7("MOBILE_IMS", 11);
        pa7 pa7Var13 = new pa7("MOBILE_CBS", 12);
        pa7 pa7Var14 = new pa7("WIFI_P2P", 13);
        pa7 pa7Var15 = new pa7("MOBILE_IA", 14);
        pa7 pa7Var16 = new pa7("MOBILE_EMERGENCY", 15);
        pa7 pa7Var17 = new pa7("PROXY", 16);
        pa7 pa7Var18 = new pa7("VPN", 17);
        pa7 pa7Var19 = new pa7("NONE", 18);
        E = new pa7[]{pa7Var, pa7Var2, pa7Var3, pa7Var4, pa7Var5, pa7Var6, pa7Var7, pa7Var8, pa7Var9, pa7Var10, pa7Var11, pa7Var12, pa7Var13, pa7Var14, pa7Var15, pa7Var16, pa7Var17, pa7Var18, pa7Var19};
        SparseArray sparseArray = new SparseArray();
        D = sparseArray;
        sparseArray.put(0, pa7Var);
        sparseArray.put(1, pa7Var2);
        sparseArray.put(2, pa7Var3);
        sparseArray.put(3, pa7Var4);
        sparseArray.put(4, pa7Var5);
        sparseArray.put(5, pa7Var6);
        sparseArray.put(6, pa7Var7);
        sparseArray.put(7, pa7Var8);
        sparseArray.put(8, pa7Var9);
        sparseArray.put(9, pa7Var10);
        sparseArray.put(10, pa7Var11);
        sparseArray.put(11, pa7Var12);
        sparseArray.put(12, pa7Var13);
        sparseArray.put(13, pa7Var14);
        sparseArray.put(14, pa7Var15);
        sparseArray.put(15, pa7Var16);
        sparseArray.put(16, pa7Var17);
        sparseArray.put(17, pa7Var18);
        sparseArray.put(-1, pa7Var19);
    }

    public static pa7 valueOf(String str) {
        return (pa7) Enum.valueOf(pa7.class, str);
    }

    public static pa7[] values() {
        return (pa7[]) E.clone();
    }
}
