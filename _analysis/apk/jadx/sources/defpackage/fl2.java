package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class fl2 {
    public static final fl2 D;
    public static final fl2 E;
    public static final fl2 F;
    public static final fl2 G;
    public static final fl2 H;
    public static final /* synthetic */ fl2[] I;

    static {
        fl2 fl2Var = new fl2("CPU_ACQUIRED", 0);
        D = fl2Var;
        fl2 fl2Var2 = new fl2("BLOCKING", 1);
        E = fl2Var2;
        fl2 fl2Var3 = new fl2("PARKING", 2);
        F = fl2Var3;
        fl2 fl2Var4 = new fl2("DORMANT", 3);
        G = fl2Var4;
        fl2 fl2Var5 = new fl2("TERMINATED", 4);
        H = fl2Var5;
        I = new fl2[]{fl2Var, fl2Var2, fl2Var3, fl2Var4, fl2Var5};
    }

    public static fl2 valueOf(String str) {
        return (fl2) Enum.valueOf(fl2.class, str);
    }

    public static fl2[] values() {
        return (fl2[]) I.clone();
    }
}
