package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wn3 {
    public static final wn3 D;
    public static final wn3 E;
    public static final wn3 F;
    public static final /* synthetic */ wn3[] G;

    static {
        wn3 wn3Var = new wn3("PreEnter", 0);
        D = wn3Var;
        wn3 wn3Var2 = new wn3("Visible", 1);
        E = wn3Var2;
        wn3 wn3Var3 = new wn3("PostExit", 2);
        F = wn3Var3;
        G = new wn3[]{wn3Var, wn3Var2, wn3Var3};
    }

    public static wn3 valueOf(String str) {
        return (wn3) Enum.valueOf(wn3.class, str);
    }

    public static wn3[] values() {
        return (wn3[]) G.clone();
    }
}
