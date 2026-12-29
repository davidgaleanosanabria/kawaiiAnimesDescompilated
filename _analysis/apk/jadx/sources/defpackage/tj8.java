package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tj8 {
    public static final tj8 D;
    public static final /* synthetic */ tj8[] E;

    static {
        tj8 tj8Var = new tj8("DEFAULT", 0);
        D = tj8Var;
        tj8 tj8Var2 = new tj8("UNMETERED_ONLY", 1);
        tj8 tj8Var3 = new tj8("UNMETERED_OR_DAILY", 2);
        tj8 tj8Var4 = new tj8("FAST_IF_RADIO_AWAKE", 3);
        tj8 tj8Var5 = new tj8("NEVER", 4);
        tj8 tj8Var6 = new tj8("UNRECOGNIZED", 5);
        E = new tj8[]{tj8Var, tj8Var2, tj8Var3, tj8Var4, tj8Var5, tj8Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, tj8Var);
        sparseArray.put(1, tj8Var2);
        sparseArray.put(2, tj8Var3);
        sparseArray.put(3, tj8Var4);
        sparseArray.put(4, tj8Var5);
        sparseArray.put(-1, tj8Var6);
    }

    public static tj8 valueOf(String str) {
        return (tj8) Enum.valueOf(tj8.class, str);
    }

    public static tj8[] values() {
        return (tj8[]) E.clone();
    }
}
