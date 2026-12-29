package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e38 {
    public static final e38 D;
    public static final e38 E;
    public static final e38 F;
    public static final /* synthetic */ e38[] G;

    static {
        e38 e38Var = new e38("Initial", 0);
        D = e38Var;
        e38 e38Var2 = new e38("Main", 1);
        E = e38Var2;
        e38 e38Var3 = new e38("Final", 2);
        F = e38Var3;
        G = new e38[]{e38Var, e38Var2, e38Var3};
    }

    public static e38 valueOf(String str) {
        return (e38) Enum.valueOf(e38.class, str);
    }

    public static e38[] values() {
        return (e38[]) G.clone();
    }
}
