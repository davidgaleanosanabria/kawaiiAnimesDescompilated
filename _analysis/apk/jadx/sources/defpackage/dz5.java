package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dz5 {
    public static final dz5 D;
    public static final dz5 E;
    public static final dz5 F;
    public static final dz5 G;
    public static final dz5 H;
    public static final /* synthetic */ dz5[] I;

    static {
        dz5 dz5Var = new dz5("Measuring", 0);
        D = dz5Var;
        dz5 dz5Var2 = new dz5("LookaheadMeasuring", 1);
        E = dz5Var2;
        dz5 dz5Var3 = new dz5("LayingOut", 2);
        F = dz5Var3;
        dz5 dz5Var4 = new dz5("LookaheadLayingOut", 3);
        G = dz5Var4;
        dz5 dz5Var5 = new dz5("Idle", 4);
        H = dz5Var5;
        I = new dz5[]{dz5Var, dz5Var2, dz5Var3, dz5Var4, dz5Var5};
    }

    public static dz5 valueOf(String str) {
        return (dz5) Enum.valueOf(dz5.class, str);
    }

    public static dz5[] values() {
        return (dz5[]) I.clone();
    }
}
