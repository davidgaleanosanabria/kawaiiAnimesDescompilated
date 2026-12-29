package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cp3 {
    public static final cp3 D;
    public static final cp3 E;
    public static final cp3 F;
    public static final /* synthetic */ cp3[] G;

    static {
        cp3 cp3Var = new cp3("SHOW", 0);
        D = cp3Var;
        cp3 cp3Var2 = new cp3("SKIP_ALTERNATE_TURN", 1);
        E = cp3Var2;
        cp3 cp3Var3 = new cp3("EXEMPT", 2);
        F = cp3Var3;
        G = new cp3[]{cp3Var, cp3Var2, cp3Var3};
    }

    public static cp3 valueOf(String str) {
        return (cp3) Enum.valueOf(cp3.class, str);
    }

    public static cp3[] values() {
        return (cp3[]) G.clone();
    }
}
