package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ic6 {
    public static final ic6 D;
    public static final ic6 E;
    public static final /* synthetic */ ic6[] F;

    static {
        ic6 ic6Var = new ic6("FULLSCREEN", 0);
        D = ic6Var;
        ic6 ic6Var2 = new ic6("REWARDED_OFFERS", 1);
        E = ic6Var2;
        F = new ic6[]{ic6Var, ic6Var2};
    }

    public static ic6 valueOf(String str) {
        return (ic6) Enum.valueOf(ic6.class, str);
    }

    public static ic6[] values() {
        return (ic6[]) F.clone();
    }
}
