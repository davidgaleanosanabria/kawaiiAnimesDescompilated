package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class to9 {
    public static final to9 D;
    public static final to9 E;
    public static final to9 F;
    public static final /* synthetic */ to9[] G;

    static {
        to9 to9Var = new to9("COMPLETED", 0);
        D = to9Var;
        to9 to9Var2 = new to9("SKIPPED", 1);
        E = to9Var2;
        to9 to9Var3 = new to9("ERROR", 2);
        F = to9Var3;
        G = new to9[]{to9Var, to9Var2, to9Var3};
    }

    public static to9 valueOf(String str) {
        return (to9) Enum.valueOf(to9.class, str);
    }

    public static to9[] values() {
        return (to9[]) G.clone();
    }
}
