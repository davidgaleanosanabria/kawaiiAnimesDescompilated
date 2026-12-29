package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e66 {
    public static final e66 D;
    public static final e66 E;
    public static final e66 F;
    public static final /* synthetic */ e66[] G;

    static {
        e66 e66Var = new e66("SYNCHRONIZED", 0);
        D = e66Var;
        e66 e66Var2 = new e66("PUBLICATION", 1);
        E = e66Var2;
        e66 e66Var3 = new e66("NONE", 2);
        F = e66Var3;
        G = new e66[]{e66Var, e66Var2, e66Var3};
    }

    public static e66 valueOf(String str) {
        return (e66) Enum.valueOf(e66.class, str);
    }

    public static e66[] values() {
        return (e66[]) G.clone();
    }
}
