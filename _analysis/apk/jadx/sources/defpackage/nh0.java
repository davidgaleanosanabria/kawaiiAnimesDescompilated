package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nh0 {
    public static final nh0 D;
    public static final nh0 E;
    public static final nh0 F;
    public static final nh0 G;
    public static final /* synthetic */ nh0[] H;

    static {
        nh0 nh0Var = new nh0("NULL", 0);
        D = nh0Var;
        nh0 nh0Var2 = new nh0("SINGLE", 1);
        E = nh0Var2;
        nh0 nh0Var3 = new nh0("LIST", 2);
        F = nh0Var3;
        nh0 nh0Var4 = new nh0("OBJECT", 3);
        G = nh0Var4;
        H = new nh0[]{nh0Var, nh0Var2, nh0Var3, nh0Var4};
    }

    public static nh0 valueOf(String str) {
        return (nh0) Enum.valueOf(nh0.class, str);
    }

    public static nh0[] values() {
        return (nh0[]) H.clone();
    }
}
