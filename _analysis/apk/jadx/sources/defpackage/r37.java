package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class r37 {
    public static final r37 D;
    public static final r37 E;
    public static final r37 F;
    public static final r37 G;
    public static final r37 H;
    public static final /* synthetic */ r37[] I;

    static {
        r37 r37Var = new r37("Idle", 0);
        D = r37Var;
        r37 r37Var2 = new r37("MutatingPendingCatchUp", 1);
        E = r37Var2;
        r37 r37Var3 = new r37("MutatingCatchingUp", 2);
        F = r37Var3;
        r37 r37Var4 = new r37("Mutating", 3);
        G = r37Var4;
        r37 r37Var5 = new r37("Handoff", 4);
        H = r37Var5;
        I = new r37[]{r37Var, r37Var2, r37Var3, r37Var4, r37Var5};
    }

    public static r37 valueOf(String str) {
        return (r37) Enum.valueOf(r37.class, str);
    }

    public static r37[] values() {
        return (r37[]) I.clone();
    }
}
