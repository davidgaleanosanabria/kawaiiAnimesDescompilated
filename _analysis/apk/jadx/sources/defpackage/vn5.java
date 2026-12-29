package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vn5 {
    public static final vn5 D;
    public static final vn5 E;
    public static final vn5 F;
    public static final /* synthetic */ vn5[] G;

    static {
        vn5 vn5Var = new vn5("INVARIANT", 0);
        D = vn5Var;
        vn5 vn5Var2 = new vn5("IN", 1);
        E = vn5Var2;
        vn5 vn5Var3 = new vn5("OUT", 2);
        F = vn5Var3;
        G = new vn5[]{vn5Var, vn5Var2, vn5Var3};
    }

    public static vn5 valueOf(String str) {
        return (vn5) Enum.valueOf(vn5.class, str);
    }

    public static vn5[] values() {
        return (vn5[]) G.clone();
    }
}
