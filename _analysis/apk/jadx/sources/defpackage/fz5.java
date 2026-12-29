package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fz5 {
    public static final fz5 D;
    public static final fz5 E;
    public static final fz5 F;
    public static final /* synthetic */ fz5[] G;

    static {
        fz5 fz5Var = new fz5("InMeasureBlock", 0);
        D = fz5Var;
        fz5 fz5Var2 = new fz5("InLayoutBlock", 1);
        E = fz5Var2;
        fz5 fz5Var3 = new fz5("NotUsed", 2);
        F = fz5Var3;
        G = new fz5[]{fz5Var, fz5Var2, fz5Var3};
    }

    public static fz5 valueOf(String str) {
        return (fz5) Enum.valueOf(fz5.class, str);
    }

    public static fz5[] values() {
        return (fz5[]) G.clone();
    }
}
