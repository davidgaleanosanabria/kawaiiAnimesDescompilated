package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class d53 {
    public static final d53 D;
    public static final d53 E;
    public static final d53 F;
    public static final d53 G;
    public static final /* synthetic */ d53[] H;

    static {
        d53 d53Var = new d53("INFO", 0);
        D = d53Var;
        d53 d53Var2 = new d53("DEBUG", 1);
        E = d53Var2;
        d53 d53Var3 = new d53("WARNING", 2);
        F = d53Var3;
        d53 d53Var4 = new d53("ERROR", 3);
        G = d53Var4;
        H = new d53[]{d53Var, d53Var2, d53Var3, d53Var4};
    }

    public static d53 valueOf(String str) {
        return (d53) Enum.valueOf(d53.class, str);
    }

    public static d53[] values() {
        return (d53[]) H.clone();
    }
}
