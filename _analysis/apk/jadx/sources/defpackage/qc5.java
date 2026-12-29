package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qc5 {
    public static final qc5 D;
    public static final qc5 E;
    public static final /* synthetic */ qc5[] F;

    static {
        qc5 qc5Var = new qc5("Min", 0);
        D = qc5Var;
        qc5 qc5Var2 = new qc5("Max", 1);
        E = qc5Var2;
        F = new qc5[]{qc5Var, qc5Var2};
    }

    public static qc5 valueOf(String str) {
        return (qc5) Enum.valueOf(qc5.class, str);
    }

    public static qc5[] values() {
        return (qc5[]) F.clone();
    }
}
