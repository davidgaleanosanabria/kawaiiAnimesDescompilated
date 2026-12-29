package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qc7 {
    public static final qc7 D;
    public static final qc7 E;
    public static final /* synthetic */ qc7[] F;

    static {
        qc7 qc7Var = new qc7("Width", 0);
        D = qc7Var;
        qc7 qc7Var2 = new qc7("Height", 1);
        E = qc7Var2;
        F = new qc7[]{qc7Var, qc7Var2};
    }

    public static qc7 valueOf(String str) {
        return (qc7) Enum.valueOf(qc7.class, str);
    }

    public static qc7[] values() {
        return (qc7[]) F.clone();
    }
}
