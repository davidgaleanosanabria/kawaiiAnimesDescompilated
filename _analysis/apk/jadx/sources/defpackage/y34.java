package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y34 {
    public static final y34 D;
    public static final y34 E;
    public static final y34 F;
    public static final /* synthetic */ y34[] G;

    static {
        y34 y34Var = new y34("Grain", 0);
        D = y34Var;
        y34 y34Var2 = new y34("SingleBranch", 1);
        E = y34Var2;
        y34 y34Var3 = new y34("DoubleBranch", 2);
        F = y34Var3;
        G = new y34[]{y34Var, y34Var2, y34Var3};
    }

    public static y34 valueOf(String str) {
        return (y34) Enum.valueOf(y34.class, str);
    }

    public static y34[] values() {
        return (y34[]) G.clone();
    }
}
