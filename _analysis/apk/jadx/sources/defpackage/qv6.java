package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qv6 {
    public static final qv6 D;
    public static final qv6 E;
    public static final qv6 F;
    public static final /* synthetic */ qv6[] G;

    static {
        qv6 qv6Var = new qv6("REQUIRED", 0);
        D = qv6Var;
        qv6 qv6Var2 = new qv6("IF_PRESENT", 1);
        E = qv6Var2;
        qv6 qv6Var3 = new qv6("DO_NOT_COPY", 2);
        F = qv6Var3;
        G = new qv6[]{qv6Var, qv6Var2, qv6Var3};
    }

    public static qv6 valueOf(String str) {
        return (qv6) Enum.valueOf(qv6.class, str);
    }

    public static qv6[] values() {
        return (qv6[]) G.clone();
    }
}
