package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wm4 {
    public static final wm4 D;
    public static final wm4 E;
    public static final wm4 F;
    public static final /* synthetic */ wm4[] G;

    static {
        wm4 wm4Var = new wm4("None", 0);
        D = wm4Var;
        wm4 wm4Var2 = new wm4("Selection", 1);
        E = wm4Var2;
        wm4 wm4Var3 = new wm4("Cursor", 2);
        F = wm4Var3;
        G = new wm4[]{wm4Var, wm4Var2, wm4Var3};
    }

    public static wm4 valueOf(String str) {
        return (wm4) Enum.valueOf(wm4.class, str);
    }

    public static wm4[] values() {
        return (wm4[]) G.clone();
    }
}
