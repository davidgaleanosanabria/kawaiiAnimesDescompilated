package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class is7 {
    public static final is7 D;
    public static final is7 E;
    public static final is7 F;
    public static final is7 G;
    public static final is7 H;
    public static final is7 I;
    public static final is7 J;
    public static final /* synthetic */ is7[] K;

    static {
        is7 is7Var = new is7("Invalid", 0);
        D = is7Var;
        is7 is7Var2 = new is7("Cancelled", 1);
        E = is7Var2;
        is7 is7Var3 = new is7("InitialPending", 2);
        F = is7Var3;
        is7 is7Var4 = new is7("RecomposePending", 3);
        G = is7Var4;
        is7 is7Var5 = new is7("Recomposing", 4);
        H = is7Var5;
        is7 is7Var6 = new is7("ApplyPending", 5);
        I = is7Var6;
        is7 is7Var7 = new is7("Applied", 6);
        J = is7Var7;
        K = new is7[]{is7Var, is7Var2, is7Var3, is7Var4, is7Var5, is7Var6, is7Var7};
    }

    public static is7 valueOf(String str) {
        return (is7) Enum.valueOf(is7.class, str);
    }

    public static is7[] values() {
        return (is7[]) K.clone();
    }
}
