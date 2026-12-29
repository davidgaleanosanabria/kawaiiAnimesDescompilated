package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ij5 {
    public static final ij5 D;
    public static final ij5 E;
    public static final ij5 F;
    public static final ij5 G;
    public static final ij5 H;
    public static final /* synthetic */ ij5[] I;

    static {
        ij5 ij5Var = new ij5("HIDDEN", 0);
        D = ij5Var;
        ij5 ij5Var2 = new ij5("VISIBLE", 1);
        E = ij5Var2;
        ij5 ij5Var3 = new ij5("DEPRECATED_LIST_METHODS", 2);
        F = ij5Var3;
        ij5 ij5Var4 = new ij5("NOT_CONSIDERED", 3);
        G = ij5Var4;
        ij5 ij5Var5 = new ij5("DROP", 4);
        H = ij5Var5;
        I = new ij5[]{ij5Var, ij5Var2, ij5Var3, ij5Var4, ij5Var5};
    }

    public static ij5 valueOf(String str) {
        return (ij5) Enum.valueOf(ij5.class, str);
    }

    public static ij5[] values() {
        return (ij5[]) I.clone();
    }
}
