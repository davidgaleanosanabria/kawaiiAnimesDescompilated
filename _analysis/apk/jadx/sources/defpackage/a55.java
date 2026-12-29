package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a55 {
    public static final a55 D;
    public static final a55 E;
    public static final a55 F;
    public static final a55 G;
    public static final /* synthetic */ a55[] H;

    static {
        a55 a55Var = new a55("Untransformed", 0);
        D = a55Var;
        a55 a55Var2 = new a55("Insertion", 1);
        E = a55Var2;
        a55 a55Var3 = new a55("Replacement", 2);
        F = a55Var3;
        a55 a55Var4 = new a55("Deletion", 3);
        G = a55Var4;
        H = new a55[]{a55Var, a55Var2, a55Var3, a55Var4};
    }

    public static a55 valueOf(String str) {
        return (a55) Enum.valueOf(a55.class, str);
    }

    public static a55[] values() {
        return (a55[]) H.clone();
    }
}
