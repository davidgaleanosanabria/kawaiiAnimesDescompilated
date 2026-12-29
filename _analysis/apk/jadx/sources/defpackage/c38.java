package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c38 {
    public static final c38 D;
    public static final c38 E;
    public static final c38 F;
    public static final c38 G;
    public static final c38 H;
    public static final /* synthetic */ c38[] I;

    static {
        c38 c38Var = new c38("None", 0);
        D = c38Var;
        c38 c38Var2 = new c38("Ambiguous", 1);
        E = c38Var2;
        c38 c38Var3 = new c38("DeepPress", 2);
        F = c38Var3;
        c38 c38Var4 = new c38("Pinch", 3);
        G = c38Var4;
        c38 c38Var5 = new c38("Pan", 4);
        H = c38Var5;
        I = new c38[]{c38Var, c38Var2, c38Var3, c38Var4, c38Var5};
    }

    public static c38 valueOf(String str) {
        return (c38) Enum.valueOf(c38.class, str);
    }

    public static c38[] values() {
        return (c38[]) I.clone();
    }
}
