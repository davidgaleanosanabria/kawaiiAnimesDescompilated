package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ru1 {
    public static final ru1 D;
    public static final ru1 E;
    public static final ru1 F;
    public static final ru1 G;
    public static final /* synthetic */ ru1[] H;

    static {
        ru1 ru1Var = new ru1("IDLE", 0);
        D = ru1Var;
        ru1 ru1Var2 = new ru1("INITIALIZING", 1);
        E = ru1Var2;
        ru1 ru1Var3 = new ru1("READY", 2);
        F = ru1Var3;
        ru1 ru1Var4 = new ru1("UNAVAILABLE", 3);
        G = ru1Var4;
        H = new ru1[]{ru1Var, ru1Var2, ru1Var3, ru1Var4};
    }

    public static ru1 valueOf(String str) {
        return (ru1) Enum.valueOf(ru1.class, str);
    }

    public static ru1[] values() {
        return (ru1[]) H.clone();
    }
}
