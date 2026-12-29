package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xt8 {
    public static final xt8 D;
    public static final xt8 E;
    public static final /* synthetic */ xt8[] F;

    static {
        xt8 xt8Var = new xt8("Restart", 0);
        D = xt8Var;
        xt8 xt8Var2 = new xt8("Reverse", 1);
        E = xt8Var2;
        F = new xt8[]{xt8Var, xt8Var2};
    }

    public static xt8 valueOf(String str) {
        return (xt8) Enum.valueOf(xt8.class, str);
    }

    public static xt8[] values() {
        return (xt8[]) F.clone();
    }
}
