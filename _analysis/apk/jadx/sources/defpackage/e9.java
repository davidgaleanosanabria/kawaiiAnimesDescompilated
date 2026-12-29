package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e9 {
    public static final e9 D;
    public static final e9 E;
    public static final e9 F;
    public static final e9 G;
    public static final e9 H;
    public static final /* synthetic */ e9[] I;

    static {
        e9 e9Var = new e9("INIT", 0);
        D = e9Var;
        e9 e9Var2 = new e9("LOADED", 1);
        E = e9Var2;
        e9 e9Var3 = new e9("SHOWING", 2);
        F = e9Var3;
        e9 e9Var4 = new e9("EXPIRED", 3);
        G = e9Var4;
        e9 e9Var5 = new e9("COMPLETED", 4);
        H = e9Var5;
        I = new e9[]{e9Var, e9Var2, e9Var3, e9Var4, e9Var5};
    }

    public static e9 valueOf(String str) {
        return (e9) Enum.valueOf(e9.class, str);
    }

    public static e9[] values() {
        return (e9[]) I.clone();
    }
}
