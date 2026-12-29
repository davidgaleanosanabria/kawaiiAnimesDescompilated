package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q93 {
    public static final q93 D;
    public static final q93 E;
    public static final q93 F;
    public static final /* synthetic */ q93[] G;

    static {
        q93 q93Var = new q93("WAITING", 0);
        D = q93Var;
        q93 q93Var2 = new q93("CONFIRMED", 1);
        E = q93Var2;
        q93 q93Var3 = new q93("UNCONFIRMED", 2);
        F = q93Var3;
        G = new q93[]{q93Var, q93Var2, q93Var3};
    }

    public static q93 valueOf(String str) {
        return (q93) Enum.valueOf(q93.class, str);
    }

    public static q93[] values() {
        return (q93[]) G.clone();
    }
}
