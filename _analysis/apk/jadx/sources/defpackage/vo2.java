package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vo2 {
    public static final vo2 D;
    public static final vo2 E;
    public static final vo2 F;
    public static final /* synthetic */ vo2[] G;

    static {
        vo2 vo2Var = new vo2("CROSSED", 0);
        D = vo2Var;
        vo2 vo2Var2 = new vo2("NOT_CROSSED", 1);
        E = vo2Var2;
        vo2 vo2Var3 = new vo2("COLLAPSED", 2);
        F = vo2Var3;
        G = new vo2[]{vo2Var, vo2Var2, vo2Var3};
    }

    public static vo2 valueOf(String str) {
        return (vo2) Enum.valueOf(vo2.class, str);
    }

    public static vo2[] values() {
        return (vo2[]) G.clone();
    }
}
