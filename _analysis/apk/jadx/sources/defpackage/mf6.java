package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mf6 {
    public static final mf6 D;
    public static final mf6 E;
    public static final mf6 F;
    public static final mf6 G;
    public static final mf6 H;
    public static final /* synthetic */ mf6[] I;

    static {
        mf6 mf6Var = new mf6("DISABLED", 0);
        D = mf6Var;
        mf6 mf6Var2 = new mf6("ERROR", 1);
        E = mf6Var2;
        mf6 mf6Var3 = new mf6("INFO", 2);
        F = mf6Var3;
        mf6 mf6Var4 = new mf6("DEBUG", 3);
        G = mf6Var4;
        mf6 mf6Var5 = new mf6("TRACE", 4);
        H = mf6Var5;
        I = new mf6[]{mf6Var, mf6Var2, mf6Var3, mf6Var4, mf6Var5};
    }

    public static mf6 valueOf(String str) {
        return (mf6) Enum.valueOf(mf6.class, str);
    }

    public static mf6[] values() {
        return (mf6[]) I.clone();
    }
}
