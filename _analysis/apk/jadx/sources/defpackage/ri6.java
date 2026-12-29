package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ri6 {
    public static final ri6 D;
    public static final ri6 E;
    public static final ri6 F;
    public static final /* synthetic */ ri6[] G;

    static {
        ri6 ri6Var = new ri6("IsPlacedInLookahead", 0);
        D = ri6Var;
        ri6 ri6Var2 = new ri6("IsPlacedInApproach", 1);
        E = ri6Var2;
        ri6 ri6Var3 = new ri6("IsNotPlaced", 2);
        F = ri6Var3;
        G = new ri6[]{ri6Var, ri6Var2, ri6Var3};
    }

    public static ri6 valueOf(String str) {
        return (ri6) Enum.valueOf(ri6.class, str);
    }

    public static ri6[] values() {
        return (ri6[]) G.clone();
    }
}
