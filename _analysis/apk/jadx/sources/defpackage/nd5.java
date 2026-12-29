package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nd5 {
    public static final nd5 D;
    public static final nd5 E;
    public static final nd5 F;
    public static final nd5 G;
    public static final /* synthetic */ nd5[] H;

    static {
        nd5 nd5Var = new nd5("LookaheadMeasurement", 0);
        D = nd5Var;
        nd5 nd5Var2 = new nd5("LookaheadPlacement", 1);
        E = nd5Var2;
        nd5 nd5Var3 = new nd5("Measurement", 2);
        F = nd5Var3;
        nd5 nd5Var4 = new nd5("Placement", 3);
        G = nd5Var4;
        H = new nd5[]{nd5Var, nd5Var2, nd5Var3, nd5Var4};
    }

    public static nd5 valueOf(String str) {
        return (nd5) Enum.valueOf(nd5.class, str);
    }

    public static nd5[] values() {
        return (nd5[]) H.clone();
    }
}
