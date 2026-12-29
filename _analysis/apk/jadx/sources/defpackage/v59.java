package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v59 {
    public static final v59 D;
    public static final v59 E;
    public static final /* synthetic */ v59[] F;

    static {
        v59 v59Var = new v59("FILL", 0);
        D = v59Var;
        v59 v59Var2 = new v59("FIT", 1);
        E = v59Var2;
        F = new v59[]{v59Var, v59Var2};
    }

    public static v59 valueOf(String str) {
        return (v59) Enum.valueOf(v59.class, str);
    }

    public static v59[] values() {
        return (v59[]) F.clone();
    }
}
