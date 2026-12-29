package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class gy9 {
    public static final gy9 D;
    public static final gy9 E;
    public static final gy9 F;
    public static final /* synthetic */ gy9[] G;

    static {
        gy9 gy9Var = new gy9("ONE_COLLECTION_PARAMETER", 0);
        D = gy9Var;
        gy9 gy9Var2 = new gy9("OBJECT_PARAMETER_NON_GENERIC", 1);
        E = gy9Var2;
        gy9 gy9Var3 = new gy9("OBJECT_PARAMETER_GENERIC", 2);
        F = gy9Var3;
        G = new gy9[]{gy9Var, gy9Var2, gy9Var3};
    }

    public static gy9 valueOf(String str) {
        return (gy9) Enum.valueOf(gy9.class, str);
    }

    public static gy9[] values() {
        return (gy9[]) G.clone();
    }
}
