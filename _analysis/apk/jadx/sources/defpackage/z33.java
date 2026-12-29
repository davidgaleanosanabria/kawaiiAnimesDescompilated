package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class z33 {
    public static final z33 D;
    public static final z33 E;
    public static final /* synthetic */ z33[] F;

    static {
        z33 z33Var = new z33("STABLE", 0);
        D = z33Var;
        z33 z33Var2 = new z33("UNSTABLE", 1);
        E = z33Var2;
        F = new z33[]{z33Var, z33Var2};
    }

    public static z33 valueOf(String str) {
        return (z33) Enum.valueOf(z33.class, str);
    }

    public static z33[] values() {
        return (z33[]) F.clone();
    }
}
