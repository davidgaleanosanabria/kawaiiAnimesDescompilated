package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sv7 {
    public static final sv7 D;
    public static final sv7 E;
    public static final sv7 F;
    public static final /* synthetic */ sv7[] G;

    static {
        sv7 sv7Var = new sv7("NORMAL", 0);
        D = sv7Var;
        sv7 sv7Var2 = new sv7("SYNCHRONOUS", 1);
        E = sv7Var2;
        sv7 sv7Var3 = new sv7("SOFTWARE_FALLBACK", 2);
        F = sv7Var3;
        G = new sv7[]{sv7Var, sv7Var2, sv7Var3};
    }

    public static sv7 valueOf(String str) {
        return (sv7) Enum.valueOf(sv7.class, str);
    }

    public static sv7[] values() {
        return (sv7[]) G.clone();
    }
}
