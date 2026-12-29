package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pp2 {
    public static final pp2 D;
    public static final pp2 E;
    public static final pp2 F;
    public static final /* synthetic */ pp2[] G;

    static {
        pp2 pp2Var = new pp2("None", 0);
        D = pp2Var;
        pp2 pp2Var2 = new pp2("Cancelled", 1);
        E = pp2Var2;
        pp2 pp2Var3 = new pp2("Redirected", 2);
        F = pp2Var3;
        G = new pp2[]{pp2Var, pp2Var2, pp2Var3, new pp2("RedirectCancelled", 3)};
    }

    public static pp2 valueOf(String str) {
        return (pp2) Enum.valueOf(pp2.class, str);
    }

    public static pp2[] values() {
        return (pp2[]) G.clone();
    }
}
