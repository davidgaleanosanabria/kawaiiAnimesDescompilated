package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vu9 {
    public static final vu9 D;
    public static final vu9 E;
    public static final /* synthetic */ vu9[] F;

    static {
        vu9 vu9Var = new vu9("Dismissed", 0);
        D = vu9Var;
        vu9 vu9Var2 = new vu9("ActionPerformed", 1);
        E = vu9Var2;
        F = new vu9[]{vu9Var, vu9Var2};
    }

    public static vu9 valueOf(String str) {
        return (vu9) Enum.valueOf(vu9.class, str);
    }

    public static vu9[] values() {
        return (vu9[]) F.clone();
    }
}
