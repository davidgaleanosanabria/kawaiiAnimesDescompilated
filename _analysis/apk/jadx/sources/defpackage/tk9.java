package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tk9 {
    public static final tk9 D;
    public static final tk9 E;
    public static final tk9 F;
    public static final tk9 G;
    public static final tk9 H;
    public static final /* synthetic */ tk9[] I;

    static {
        tk9 tk9Var = new tk9("Verbose", 0);
        D = tk9Var;
        tk9 tk9Var2 = new tk9("Debug", 1);
        E = tk9Var2;
        tk9 tk9Var3 = new tk9("Info", 2);
        F = tk9Var3;
        tk9 tk9Var4 = new tk9("Warn", 3);
        G = tk9Var4;
        tk9 tk9Var5 = new tk9("Error", 4);
        H = tk9Var5;
        I = new tk9[]{tk9Var, tk9Var2, tk9Var3, tk9Var4, tk9Var5, new tk9("Assert", 5)};
    }

    public static tk9 valueOf(String str) {
        return (tk9) Enum.valueOf(tk9.class, str);
    }

    public static tk9[] values() {
        return (tk9[]) I.clone();
    }
}
