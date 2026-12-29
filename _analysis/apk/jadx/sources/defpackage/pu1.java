package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pu1 {
    public static final pu1 D;
    public static final pu1 E;
    public static final pu1 F;
    public static final /* synthetic */ pu1[] G;

    static {
        pu1 pu1Var = new pu1("Splash", 0);
        D = pu1Var;
        pu1 pu1Var2 = new pu1("Home", 1);
        E = pu1Var2;
        pu1 pu1Var3 = new pu1("Profile", 2);
        F = pu1Var3;
        G = new pu1[]{pu1Var, pu1Var2, pu1Var3};
    }

    public static pu1 valueOf(String str) {
        return (pu1) Enum.valueOf(pu1.class, str);
    }

    public static pu1[] values() {
        return (pu1[]) G.clone();
    }
}
