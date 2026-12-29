package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class q89 {
    public static final q89 D;
    public static final q89 E;
    public static final q89 F;
    public static final /* synthetic */ q89[] G;

    static {
        q89 q89Var = new q89("NOT_INITIALIZED", 0);
        D = q89Var;
        q89 q89Var2 = new q89("INITIALIZING", 1);
        q89 q89Var3 = new q89("INITIALIZED_SUCCESSFULLY", 2);
        E = q89Var3;
        q89 q89Var4 = new q89("INITIALIZED_FAILED", 3);
        F = q89Var4;
        G = new q89[]{q89Var, q89Var2, q89Var3, q89Var4};
    }

    public static q89 valueOf(String str) {
        return (q89) Enum.valueOf(q89.class, str);
    }

    public static q89[] values() {
        return (q89[]) G.clone();
    }
}
