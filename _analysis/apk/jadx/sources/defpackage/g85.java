package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g85 {
    public static final g85 D;
    public static final g85 E;
    public static final g85 F;
    public static final /* synthetic */ g85[] G;

    static {
        g85 g85Var = new g85("Focused", 0);
        D = g85Var;
        g85 g85Var2 = new g85("UnfocusedEmpty", 1);
        E = g85Var2;
        g85 g85Var3 = new g85("UnfocusedNotEmpty", 2);
        F = g85Var3;
        G = new g85[]{g85Var, g85Var2, g85Var3};
    }

    public static g85 valueOf(String str) {
        return (g85) Enum.valueOf(g85.class, str);
    }

    public static g85[] values() {
        return (g85[]) G.clone();
    }
}
