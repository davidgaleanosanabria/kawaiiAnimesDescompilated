package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jx3 {
    public static final jx3 D;
    public static final jx3 E;
    public static final jx3 F;
    public static final jx3 G;
    public static final jx3 H;
    public static final jx3 I;
    public static final /* synthetic */ jx3[] J;

    static {
        jx3 jx3Var = new jx3("VIDEO_NOT_FOUND", 0);
        D = jx3Var;
        jx3 jx3Var2 = new jx3("SERVER_ERROR", 1);
        E = jx3Var2;
        jx3 jx3Var3 = new jx3("SERVER_UNREACHABLE", 2);
        F = jx3Var3;
        jx3 jx3Var4 = new jx3("NETWORK_ERROR", 3);
        jx3 jx3Var5 = new jx3("TIMEOUT", 4);
        G = jx3Var5;
        jx3 jx3Var6 = new jx3("PARSE_ERROR", 5);
        H = jx3Var6;
        jx3 jx3Var7 = new jx3("DECRYPTION_ERROR", 6);
        I = jx3Var7;
        J = new jx3[]{jx3Var, jx3Var2, jx3Var3, jx3Var4, jx3Var5, jx3Var6, jx3Var7};
    }

    public static jx3 valueOf(String str) {
        return (jx3) Enum.valueOf(jx3.class, str);
    }

    public static jx3[] values() {
        return (jx3[]) J.clone();
    }
}
