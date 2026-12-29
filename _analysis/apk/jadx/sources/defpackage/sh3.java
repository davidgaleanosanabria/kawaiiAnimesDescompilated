package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sh3 {
    public static final sh3 D;
    public static final sh3 E;
    public static final /* synthetic */ sh3[] F;

    static {
        sh3 sh3Var = new sh3("Closed", 0);
        D = sh3Var;
        sh3 sh3Var2 = new sh3("Open", 1);
        E = sh3Var2;
        F = new sh3[]{sh3Var, sh3Var2};
    }

    public static sh3 valueOf(String str) {
        return (sh3) Enum.valueOf(sh3.class, str);
    }

    public static sh3[] values() {
        return (sh3[]) F.clone();
    }
}
