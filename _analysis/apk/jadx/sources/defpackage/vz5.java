package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vz5 {
    public static final vz5 D;
    public static final vz5 E;
    public static final /* synthetic */ vz5[] F;

    static {
        vz5 vz5Var = new vz5("Horizontal", 0);
        D = vz5Var;
        vz5 vz5Var2 = new vz5("Vertical", 1);
        E = vz5Var2;
        F = new vz5[]{vz5Var, vz5Var2};
    }

    public static vz5 valueOf(String str) {
        return (vz5) Enum.valueOf(vz5.class, str);
    }

    public static vz5[] values() {
        return (vz5[]) F.clone();
    }
}
