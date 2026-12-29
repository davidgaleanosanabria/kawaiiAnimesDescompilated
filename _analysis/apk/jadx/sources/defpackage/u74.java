package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u74 {
    public static final u74 D;
    public static final u74 E;
    public static final u74 F;
    public static final u74 G;
    public static final /* synthetic */ u74[] H;

    static {
        u74 u74Var = new u74("Visible", 0);
        D = u74Var;
        u74 u74Var2 = new u74("Clip", 1);
        E = u74Var2;
        u74 u74Var3 = new u74("ExpandIndicator", 2);
        F = u74Var3;
        u74 u74Var4 = new u74("ExpandOrCollapseIndicator", 3);
        G = u74Var4;
        H = new u74[]{u74Var, u74Var2, u74Var3, u74Var4};
    }

    public static u74 valueOf(String str) {
        return (u74) Enum.valueOf(u74.class, str);
    }

    public static u74[] values() {
        return (u74[]) H.clone();
    }
}
