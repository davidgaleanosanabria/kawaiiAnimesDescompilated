package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wc0 {
    public static final wc0 D;
    public static final wc0 E;
    public static final wc0 F;
    public static final wc0 G;
    public static final /* synthetic */ wc0[] H;

    static {
        wc0 wc0Var = new wc0("PHONE", 0);
        D = wc0Var;
        wc0 wc0Var2 = new wc0("TABLET", 1);
        E = wc0Var2;
        wc0 wc0Var3 = new wc0("TELEVISION", 2);
        F = wc0Var3;
        wc0 wc0Var4 = new wc0("DESKTOP", 3);
        G = wc0Var4;
        H = new wc0[]{wc0Var, wc0Var2, wc0Var3, wc0Var4};
    }

    public static wc0 valueOf(String str) {
        return (wc0) Enum.valueOf(wc0.class, str);
    }

    public static wc0[] values() {
        return (wc0[]) H.clone();
    }
}
