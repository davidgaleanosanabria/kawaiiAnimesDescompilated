package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o09 {
    public static final o09 D;
    public static final o09 E;
    public static final /* synthetic */ o09[] F;

    static {
        o09 o09Var = new o09("Constant", 0);
        D = o09Var;
        o09 o09Var2 = new o09("Parameter", 1);
        E = o09Var2;
        F = new o09[]{o09Var, o09Var2};
    }

    public static o09 valueOf(String str) {
        return (o09) Enum.valueOf(o09.class, str);
    }

    public static o09[] values() {
        return (o09[]) F.clone();
    }
}
