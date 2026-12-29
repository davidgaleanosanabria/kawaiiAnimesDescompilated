package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class co8 {
    public static final co8 D;
    public static final co8 E;
    public static final co8 F;
    public static final co8 G;
    public static final co8 H;
    public static final co8 I;
    public static final /* synthetic */ co8[] J;

    static {
        co8 co8Var = new co8("ShutDown", 0);
        D = co8Var;
        co8 co8Var2 = new co8("ShuttingDown", 1);
        E = co8Var2;
        co8 co8Var3 = new co8("Inactive", 2);
        F = co8Var3;
        co8 co8Var4 = new co8("InactivePendingWork", 3);
        G = co8Var4;
        co8 co8Var5 = new co8("Idle", 4);
        H = co8Var5;
        co8 co8Var6 = new co8("PendingWork", 5);
        I = co8Var6;
        J = new co8[]{co8Var, co8Var2, co8Var3, co8Var4, co8Var5, co8Var6};
    }

    public static co8 valueOf(String str) {
        return (co8) Enum.valueOf(co8.class, str);
    }

    public static co8[] values() {
        return (co8[]) J.clone();
    }
}
