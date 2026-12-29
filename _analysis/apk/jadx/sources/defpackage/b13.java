package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class b13 {
    public static final b13 D;
    public static final b13 E;
    public static final b13 F;
    public static final /* synthetic */ b13[] G;

    static {
        b13 b13Var = new b13("WARNING", 0);
        D = b13Var;
        b13 b13Var2 = new b13("ERROR", 1);
        E = b13Var2;
        b13 b13Var3 = new b13("HIDDEN", 2);
        F = b13Var3;
        G = new b13[]{b13Var, b13Var2, b13Var3};
    }

    public static b13 valueOf(String str) {
        return (b13) Enum.valueOf(b13.class, str);
    }

    public static b13[] values() {
        return (b13[]) G.clone();
    }
}
