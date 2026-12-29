package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class d72 {
    public static final d72 D;
    public static final /* synthetic */ d72[] E;

    /* JADX INFO: Fake field, exist only in values array */
    d72 EF0;

    static {
        d72 d72Var = new d72("NOT_SET", 0);
        d72 d72Var2 = new d72("EVENT_OVERRIDE", 1);
        D = d72Var2;
        E = new d72[]{d72Var, d72Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, d72Var);
        sparseArray.put(5, d72Var2);
    }

    public static d72 valueOf(String str) {
        return (d72) Enum.valueOf(d72.class, str);
    }

    public static d72[] values() {
        return (d72[]) E.clone();
    }
}
