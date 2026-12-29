package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class tp9 {
    public static final tp9 D;
    public static final tp9 E;
    public static final tp9 F;
    public static final /* synthetic */ tp9[] G;

    static {
        tp9 tp9Var = new tp9("FUNCTION", 0);
        D = tp9Var;
        tp9 tp9Var2 = new tp9("PROPERTY", 1);
        E = tp9Var2;
        tp9 tp9Var3 = new tp9("FIELD_IN_JAVA_CLASS", 2);
        F = tp9Var3;
        G = new tp9[]{tp9Var, tp9Var2, tp9Var3};
    }

    public static tp9 valueOf(String str) {
        return (tp9) Enum.valueOf(tp9.class, str);
    }

    public static tp9[] values() {
        return (tp9[]) G.clone();
    }
}
