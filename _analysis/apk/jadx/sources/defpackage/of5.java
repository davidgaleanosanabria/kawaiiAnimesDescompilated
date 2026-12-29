package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class of5 {
    public static final of5 D;
    public static final of5 E;
    public static final of5 F;
    public static final /* synthetic */ of5[] G;

    static {
        of5 of5Var = new of5("INFLEXIBLE", 0);
        D = of5Var;
        of5 of5Var2 = new of5("FLEXIBLE_UPPER_BOUND", 1);
        E = of5Var2;
        of5 of5Var3 = new of5("FLEXIBLE_LOWER_BOUND", 2);
        F = of5Var3;
        G = new of5[]{of5Var, of5Var2, of5Var3};
    }

    public static of5 valueOf(String str) {
        return (of5) Enum.valueOf(of5.class, str);
    }

    public static of5[] values() {
        return (of5[]) G.clone();
    }
}
