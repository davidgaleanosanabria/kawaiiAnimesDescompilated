package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class x63 {
    public static final x63 D;
    public static final x63 E;
    public static final x63 F;
    public static final /* synthetic */ x63[] G;

    static {
        x63 x63Var = new x63("Vertical", 0);
        D = x63Var;
        x63 x63Var2 = new x63("Horizontal", 1);
        E = x63Var2;
        x63 x63Var3 = new x63("Both", 2);
        F = x63Var3;
        G = new x63[]{x63Var, x63Var2, x63Var3};
    }

    public static x63 valueOf(String str) {
        return (x63) Enum.valueOf(x63.class, str);
    }

    public static x63[] values() {
        return (x63[]) G.clone();
    }
}
