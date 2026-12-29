package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pc5 {
    public static final pc5 D;
    public static final pc5 E;
    public static final /* synthetic */ pc5[] F;

    static {
        pc5 pc5Var = new pc5("Min", 0);
        D = pc5Var;
        pc5 pc5Var2 = new pc5("Max", 1);
        E = pc5Var2;
        F = new pc5[]{pc5Var, pc5Var2};
    }

    public static pc5 valueOf(String str) {
        return (pc5) Enum.valueOf(pc5.class, str);
    }

    public static pc5[] values() {
        return (pc5[]) F.clone();
    }
}
