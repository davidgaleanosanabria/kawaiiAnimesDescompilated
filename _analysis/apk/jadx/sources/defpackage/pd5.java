package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pd5 {
    public static final pd5 D;
    public static final pd5 E;
    public static final pd5 F;
    public static final pd5 G;
    public static final /* synthetic */ pd5[] H;

    static {
        pd5 pd5Var = new pd5("IGNORED", 0);
        D = pd5Var;
        pd5 pd5Var2 = new pd5("SCHEDULED", 1);
        E = pd5Var2;
        pd5 pd5Var3 = new pd5("DEFERRED", 2);
        F = pd5Var3;
        pd5 pd5Var4 = new pd5("IMMINENT", 3);
        G = pd5Var4;
        H = new pd5[]{pd5Var, pd5Var2, pd5Var3, pd5Var4};
    }

    public static pd5 valueOf(String str) {
        return (pd5) Enum.valueOf(pd5.class, str);
    }

    public static pd5[] values() {
        return (pd5[]) H.clone();
    }
}
