package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ij9 {
    public static final ij9 D;
    public static final ij9 E;
    public static final /* synthetic */ ij9[] F;

    static {
        ij9 ij9Var = new ij9("CRASHLYTICS", 0);
        D = ij9Var;
        ij9 ij9Var2 = new ij9("PERFORMANCE", 1);
        E = ij9Var2;
        F = new ij9[]{ij9Var, ij9Var2, new ij9("MATT_SAYS_HI", 2)};
    }

    public static ij9 valueOf(String str) {
        return (ij9) Enum.valueOf(ij9.class, str);
    }

    public static ij9[] values() {
        return (ij9[]) F.clone();
    }
}
