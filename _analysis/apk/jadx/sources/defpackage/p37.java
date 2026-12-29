package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class p37 {
    public static final p37 D;
    public static final p37 E;
    public static final p37 F;
    public static final /* synthetic */ p37[] G;

    static {
        p37 p37Var = new p37("Default", 0);
        D = p37Var;
        p37 p37Var2 = new p37("UserInput", 1);
        E = p37Var2;
        p37 p37Var3 = new p37("PreventUserInput", 2);
        F = p37Var3;
        G = new p37[]{p37Var, p37Var2, p37Var3};
    }

    public static p37 valueOf(String str) {
        return (p37) Enum.valueOf(p37.class, str);
    }

    public static p37[] values() {
        return (p37[]) G.clone();
    }
}
