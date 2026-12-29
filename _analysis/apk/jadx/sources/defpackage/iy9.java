package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class iy9 {
    public static final iy9 E;
    public static final iy9 F;
    public static final iy9 G;
    public static final hy9 H;
    public static final /* synthetic */ iy9[] I;
    public final Object D;

    static {
        iy9 iy9Var = new iy9(0, null, "NULL");
        E = iy9Var;
        iy9 iy9Var2 = new iy9(1, -1, "INDEX");
        F = iy9Var2;
        iy9 iy9Var3 = new iy9(2, Boolean.FALSE, "FALSE");
        G = iy9Var3;
        hy9 hy9Var = new hy9(3, null, "MAP_GET_OR_DEFAULT");
        H = hy9Var;
        I = new iy9[]{iy9Var, iy9Var2, iy9Var3, hy9Var};
    }

    public iy9(int i, Object obj, String str) {
        super(str, i);
        this.D = obj;
    }

    public static iy9 valueOf(String str) {
        return (iy9) Enum.valueOf(iy9.class, str);
    }

    public static iy9[] values() {
        return (iy9[]) I.clone();
    }
}
