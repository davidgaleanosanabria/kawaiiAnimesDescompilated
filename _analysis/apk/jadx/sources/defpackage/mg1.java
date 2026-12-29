package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class mg1 {
    public static final mg1 D;
    public static final mg1 E;
    public static final /* synthetic */ mg1[] F;

    static {
        mg1 mg1Var = new mg1("LOCAL", 0);
        D = mg1Var;
        mg1 mg1Var2 = new mg1("REMOTE", 1);
        E = mg1Var2;
        F = new mg1[]{mg1Var, mg1Var2};
    }

    public static mg1 valueOf(String str) {
        return (mg1) Enum.valueOf(mg1.class, str);
    }

    public static mg1[] values() {
        return (mg1[]) F.clone();
    }
}
