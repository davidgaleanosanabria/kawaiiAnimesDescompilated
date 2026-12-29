package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class it5 {
    public static final it5 D;
    public static final it5 E;
    public static final it5 F;
    public static final /* synthetic */ it5[] G;

    static {
        it5 it5Var = new it5("WARNING", 0);
        D = it5Var;
        it5 it5Var2 = new it5("ERROR", 1);
        E = it5Var2;
        it5 it5Var3 = new it5("HIDDEN", 2);
        F = it5Var3;
        G = new it5[]{it5Var, it5Var2, it5Var3};
    }

    public static it5 valueOf(String str) {
        return (it5) Enum.valueOf(it5.class, str);
    }

    public static it5[] values() {
        return (it5[]) G.clone();
    }
}
