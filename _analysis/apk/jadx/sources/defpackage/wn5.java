package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class wn5 {
    public static final wn5 D;
    public static final wn5 E;
    public static final wn5 F;
    public static final wn5 G;
    public static final /* synthetic */ wn5[] H;

    static {
        wn5 wn5Var = new wn5("PUBLIC", 0);
        D = wn5Var;
        wn5 wn5Var2 = new wn5("PROTECTED", 1);
        E = wn5Var2;
        wn5 wn5Var3 = new wn5("INTERNAL", 2);
        F = wn5Var3;
        wn5 wn5Var4 = new wn5("PRIVATE", 3);
        G = wn5Var4;
        H = new wn5[]{wn5Var, wn5Var2, wn5Var3, wn5Var4};
    }

    public static wn5 valueOf(String str) {
        return (wn5) Enum.valueOf(wn5.class, str);
    }

    public static wn5[] values() {
        return (wn5[]) H.clone();
    }
}
