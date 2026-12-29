package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jh2 {
    public static final jh2 D;
    public static final jh2 E;
    public static final /* synthetic */ jh2[] F;

    static {
        jh2 jh2Var = new jh2("VIEW_APPEAR", 0);
        D = jh2Var;
        jh2 jh2Var2 = new jh2("VIEW_DISAPPEAR", 1);
        E = jh2Var2;
        F = new jh2[]{jh2Var, jh2Var2};
    }

    public static jh2 valueOf(String str) {
        return (jh2) Enum.valueOf(jh2.class, str);
    }

    public static jh2[] values() {
        return (jh2[]) F.clone();
    }
}
