package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ha3 {
    public static final ha3 D;
    public static final ha3 E;
    public static final /* synthetic */ ha3[] F;

    static {
        ha3 ha3Var = new ha3("html", 0);
        D = ha3Var;
        ha3 ha3Var2 = new ha3("xml", 1);
        E = ha3Var2;
        F = new ha3[]{ha3Var, ha3Var2};
    }

    public static ha3 valueOf(String str) {
        return (ha3) Enum.valueOf(ha3.class, str);
    }

    public static ha3[] values() {
        return (ha3[]) F.clone();
    }
}
