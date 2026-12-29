package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ba0 {
    public static final ba0 D;
    public static final ba0 E;
    public static final ba0 F;
    public static final ba0 G;
    public static final ba0 H;
    public static final ba0 I;
    public static final ba0 J;
    public static final /* synthetic */ ba0[] K;

    static {
        ba0 ba0Var = new ba0("Paragraph", 0);
        D = ba0Var;
        ba0 ba0Var2 = new ba0("Span", 1);
        E = ba0Var2;
        ba0 ba0Var3 = new ba0("VerbatimTts", 2);
        F = ba0Var3;
        ba0 ba0Var4 = new ba0("Url", 3);
        G = ba0Var4;
        ba0 ba0Var5 = new ba0("Link", 4);
        H = ba0Var5;
        ba0 ba0Var6 = new ba0("Clickable", 5);
        I = ba0Var6;
        ba0 ba0Var7 = new ba0("String", 6);
        J = ba0Var7;
        K = new ba0[]{ba0Var, ba0Var2, ba0Var3, ba0Var4, ba0Var5, ba0Var6, ba0Var7};
    }

    public static ba0 valueOf(String str) {
        return (ba0) Enum.valueOf(ba0.class, str);
    }

    public static ba0[] values() {
        return (ba0[]) K.clone();
    }
}
