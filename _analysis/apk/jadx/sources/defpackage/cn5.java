package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class cn5 {
    public static final cn5 D;
    public static final cn5 E;
    public static final cn5 F;
    public static final cn5 G;
    public static final /* synthetic */ cn5[] H;

    static {
        cn5 cn5Var = new cn5("INSTANCE", 0);
        D = cn5Var;
        cn5 cn5Var2 = new cn5("CONTEXT", 1);
        E = cn5Var2;
        cn5 cn5Var3 = new cn5("EXTENSION_RECEIVER", 2);
        F = cn5Var3;
        cn5 cn5Var4 = new cn5("VALUE", 3);
        G = cn5Var4;
        H = new cn5[]{cn5Var, cn5Var2, cn5Var3, cn5Var4};
    }

    public static cn5 valueOf(String str) {
        return (cn5) Enum.valueOf(cn5.class, str);
    }

    public static cn5[] values() {
        return (cn5[]) H.clone();
    }
}
