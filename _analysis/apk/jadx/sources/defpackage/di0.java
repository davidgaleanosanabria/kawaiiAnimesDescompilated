package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class di0 {
    public static final di0 D;
    public static final di0 E;
    public static final /* synthetic */ di0[] F;

    static {
        di0 di0Var = new di0("SEQUENTIAL", 0);
        D = di0Var;
        di0 di0Var2 = new di0("CONCURRENT", 1);
        E = di0Var2;
        F = new di0[]{di0Var, di0Var2};
    }

    public static di0 valueOf(String str) {
        return (di0) Enum.valueOf(di0.class, str);
    }

    public static di0[] values() {
        return (di0[]) F.clone();
    }
}
