package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class df3 {
    public static final df3 D;
    public static final df3 E;
    public static final df3 F;
    public static final /* synthetic */ df3[] G;

    static {
        df3 df3Var = new df3("Yes", 0);
        D = df3Var;
        df3 df3Var2 = new df3("No", 1);
        E = df3Var2;
        df3 df3Var3 = new df3("NotInitialized", 2);
        F = df3Var3;
        G = new df3[]{df3Var, df3Var2, df3Var3};
    }

    public static df3 valueOf(String str) {
        return (df3) Enum.valueOf(df3.class, str);
    }

    public static df3[] values() {
        return (df3[]) G.clone();
    }
}
