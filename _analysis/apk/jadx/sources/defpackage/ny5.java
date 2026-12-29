package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ny5 {
    public static final ny5 D;
    public static final ny5 E;
    public static final /* synthetic */ ny5[] F;

    static {
        ny5 ny5Var = new ny5("Ltr", 0);
        D = ny5Var;
        ny5 ny5Var2 = new ny5("Rtl", 1);
        E = ny5Var2;
        F = new ny5[]{ny5Var, ny5Var2};
    }

    public static ny5 valueOf(String str) {
        return (ny5) Enum.valueOf(ny5.class, str);
    }

    public static ny5[] values() {
        return (ny5[]) F.clone();
    }
}
