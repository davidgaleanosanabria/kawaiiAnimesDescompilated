package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u59 {
    public static final u59 D;
    public static final u59 E;
    public static final u59 F;
    public static final u59 G;
    public static final u59 H;
    public static final /* synthetic */ u59[] I;

    static {
        u59 u59Var = new u59("TopBar", 0);
        D = u59Var;
        u59 u59Var2 = new u59("MainContent", 1);
        E = u59Var2;
        u59 u59Var3 = new u59("Snackbar", 2);
        F = u59Var3;
        u59 u59Var4 = new u59("Fab", 3);
        G = u59Var4;
        u59 u59Var5 = new u59("BottomBar", 4);
        H = u59Var5;
        I = new u59[]{u59Var, u59Var2, u59Var3, u59Var4, u59Var5};
    }

    public static u59 valueOf(String str) {
        return (u59) Enum.valueOf(u59.class, str);
    }

    public static u59[] values() {
        return (u59[]) I.clone();
    }
}
