package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef7 {
    public static final ef7 D;
    public static final ef7 E;
    public static final ef7 F;
    public static final /* synthetic */ ef7[] G;

    static {
        ef7 ef7Var = new ef7("FORCE_FLEXIBILITY", 0);
        D = ef7Var;
        ef7 ef7Var2 = new ef7("NULLABLE", 1);
        E = ef7Var2;
        ef7 ef7Var3 = new ef7("NOT_NULL", 2);
        F = ef7Var3;
        G = new ef7[]{ef7Var, ef7Var2, ef7Var3};
    }

    public static ef7 valueOf(String str) {
        return (ef7) Enum.valueOf(ef7.class, str);
    }

    public static ef7[] values() {
        return (ef7[]) G.clone();
    }
}
