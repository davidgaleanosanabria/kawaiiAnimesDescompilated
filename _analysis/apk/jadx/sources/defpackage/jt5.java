package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jt5 {
    public static final jt5 D;
    public static final jt5 E;
    public static final jt5 F;
    public static final jt5 G;
    public static final /* synthetic */ jt5[] H;

    static {
        jt5 jt5Var = new jt5("LANGUAGE_VERSION", 0);
        D = jt5Var;
        jt5 jt5Var2 = new jt5("COMPILER_VERSION", 1);
        E = jt5Var2;
        jt5 jt5Var3 = new jt5("API_VERSION", 2);
        F = jt5Var3;
        jt5 jt5Var4 = new jt5("UNKNOWN", 3);
        G = jt5Var4;
        H = new jt5[]{jt5Var, jt5Var2, jt5Var3, jt5Var4};
    }

    public static jt5 valueOf(String str) {
        return (jt5) Enum.valueOf(jt5.class, str);
    }

    public static jt5[] values() {
        return (jt5[]) H.clone();
    }
}
