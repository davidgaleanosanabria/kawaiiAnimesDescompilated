package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u38 {
    public static final u38 D;
    public static final u38 E;
    public static final u38 F;
    public static final /* synthetic */ u38[] G;

    static {
        u38 u38Var = new u38("NO_INTERNET", 0);
        D = u38Var;
        u38 u38Var2 = new u38("CONNECTION_BLOCKED", 1);
        E = u38Var2;
        u38 u38Var3 = new u38("LOAD_FAILED", 2);
        F = u38Var3;
        G = new u38[]{u38Var, u38Var2, u38Var3};
    }

    public static u38 valueOf(String str) {
        return (u38) Enum.valueOf(u38.class, str);
    }

    public static u38[] values() {
        return (u38[]) G.clone();
    }
}
