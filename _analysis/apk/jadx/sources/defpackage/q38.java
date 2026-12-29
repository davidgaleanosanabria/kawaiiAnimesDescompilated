package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q38 {
    public static final q38 D;
    public static final q38 E;
    public static final q38 F;
    public static final /* synthetic */ q38[] G;

    static {
        q38 q38Var = new q38("Unknown", 0);
        D = q38Var;
        q38 q38Var2 = new q38("Dispatching", 1);
        E = q38Var2;
        q38 q38Var3 = new q38("NotDispatching", 2);
        F = q38Var3;
        G = new q38[]{q38Var, q38Var2, q38Var3};
    }

    public static q38 valueOf(String str) {
        return (q38) Enum.valueOf(q38.class, str);
    }

    public static q38[] values() {
        return (q38[]) G.clone();
    }
}
