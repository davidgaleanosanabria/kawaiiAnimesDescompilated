package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ts5 {
    public static final ts5 D;
    public static final ts5 E;
    public static final ts5 F;
    public static final /* synthetic */ ts5[] G;

    static {
        ts5 ts5Var = new ts5("RETURNS_CONSTANT", 0);
        D = ts5Var;
        ts5 ts5Var2 = new ts5("CALLS", 1);
        E = ts5Var2;
        ts5 ts5Var3 = new ts5("RETURNS_NOT_NULL", 2);
        F = ts5Var3;
        G = new ts5[]{ts5Var, ts5Var2, ts5Var3};
    }

    public static ts5 valueOf(String str) {
        return (ts5) Enum.valueOf(ts5.class, str);
    }

    public static ts5[] values() {
        return (ts5[]) G.clone();
    }
}
