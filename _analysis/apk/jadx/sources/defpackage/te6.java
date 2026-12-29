package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class te6 {
    public static final te6 D;
    public static final te6 E;
    public static final te6 F;
    public static final /* synthetic */ te6[] G;

    static {
        te6 te6Var = new te6("NOT_COMPUTED", 0);
        D = te6Var;
        te6 te6Var2 = new te6("COMPUTING", 1);
        E = te6Var2;
        te6 te6Var3 = new te6("RECURSION_WAS_DETECTED", 2);
        F = te6Var3;
        G = new te6[]{te6Var, te6Var2, te6Var3};
    }

    public static te6 valueOf(String str) {
        return (te6) Enum.valueOf(te6.class, str);
    }

    public static te6[] values() {
        return (te6[]) G.clone();
    }
}
