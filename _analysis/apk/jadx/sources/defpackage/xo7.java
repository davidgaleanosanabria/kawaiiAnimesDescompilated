package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class xo7 {
    public static final xo7 D;
    public static final xo7 E;
    public static final xo7 F;
    public static final /* synthetic */ xo7[] G;

    static {
        xo7 xo7Var = new xo7("ALL", 0);
        D = xo7Var;
        xo7 xo7Var2 = new xo7("ONLY_NON_SYNTHESIZED", 1);
        E = xo7Var2;
        xo7 xo7Var3 = new xo7("NONE", 2);
        F = xo7Var3;
        G = new xo7[]{xo7Var, xo7Var2, xo7Var3};
    }

    public static xo7 valueOf(String str) {
        return (xo7) Enum.valueOf(xo7.class, str);
    }

    public static xo7[] values() {
        return (xo7[]) G.clone();
    }
}
