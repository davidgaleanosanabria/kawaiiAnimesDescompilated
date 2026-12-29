package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class wg7 {
    public static final wg7 D;
    public static final wg7 E;
    public static final wg7 F;
    public static final wg7 G;
    public static final wg7 H;
    public static final wg7 I;
    public static final /* synthetic */ wg7[] J;

    static {
        wg7 wg7Var = new wg7("REQUEST_SUCCESS", 0);
        D = wg7Var;
        wg7 wg7Var2 = new wg7("REQUEST_FAILED", 1);
        E = wg7Var2;
        wg7 wg7Var3 = new wg7("ON_CONTENT_READY", 2);
        F = wg7Var3;
        wg7 wg7Var4 = new wg7("ON_CONTENT_SHOW", 3);
        G = wg7Var4;
        wg7 wg7Var5 = new wg7("ON_CONTENT_DISMISS", 4);
        H = wg7Var5;
        wg7 wg7Var6 = new wg7("SHOW_FAILED", 5);
        I = wg7Var6;
        J = new wg7[]{wg7Var, wg7Var2, wg7Var3, wg7Var4, wg7Var5, wg7Var6};
    }

    public static wg7 valueOf(String str) {
        return (wg7) Enum.valueOf(wg7.class, str);
    }

    public static wg7[] values() {
        return (wg7[]) J.clone();
    }
}
