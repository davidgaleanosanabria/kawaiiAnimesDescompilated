package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class p76 {
    public static final p76 D;
    public static final p76 E;
    public static final p76 F;
    public static final p76 G;
    public static final p76 H;
    public static final /* synthetic */ p76[] I;

    static {
        p76 p76Var = new p76("DEBUG", 0);
        D = p76Var;
        p76 p76Var2 = new p76("INFO", 1);
        E = p76Var2;
        p76 p76Var3 = new p76("WARNING", 2);
        F = p76Var3;
        p76 p76Var4 = new p76("ERROR", 3);
        G = p76Var4;
        p76 p76Var5 = new p76("NONE", 4);
        H = p76Var5;
        I = new p76[]{p76Var, p76Var2, p76Var3, p76Var4, p76Var5};
    }

    public static p76 valueOf(String str) {
        return (p76) Enum.valueOf(p76.class, str);
    }

    public static p76[] values() {
        return (p76[]) I.clone();
    }
}
