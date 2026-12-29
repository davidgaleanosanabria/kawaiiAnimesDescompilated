package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sc5 {
    public static final sc5 D;
    public static final sc5 E;
    public static final /* synthetic */ sc5[] F;

    static {
        sc5 sc5Var = new sc5("Width", 0);
        D = sc5Var;
        sc5 sc5Var2 = new sc5("Height", 1);
        E = sc5Var2;
        F = new sc5[]{sc5Var, sc5Var2};
    }

    public static sc5 valueOf(String str) {
        return (sc5) Enum.valueOf(sc5.class, str);
    }

    public static sc5[] values() {
        return (sc5[]) F.clone();
    }
}
