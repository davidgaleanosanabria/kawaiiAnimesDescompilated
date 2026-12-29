package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v97 {
    public static final v97 D;
    public static final v97 E;
    public static final /* synthetic */ v97[] F;

    static {
        v97 v97Var = new v97("Visible", 0);
        D = v97Var;
        v97 v97Var2 = new v97("Hidden", 1);
        E = v97Var2;
        F = new v97[]{v97Var, v97Var2};
    }

    public static v97 valueOf(String str) {
        return (v97) Enum.valueOf(v97.class, str);
    }

    public static v97[] values() {
        return (v97[]) F.clone();
    }
}
