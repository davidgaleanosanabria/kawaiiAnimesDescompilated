package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ur9 {
    public static final ur9 D;
    public static final ur9 E;
    public static final /* synthetic */ ur9[] F;

    static {
        ur9 ur9Var = new ur9("THUMB", 0);
        D = ur9Var;
        ur9 ur9Var2 = new ur9("TRACK", 1);
        E = ur9Var2;
        F = new ur9[]{ur9Var, ur9Var2};
    }

    public static ur9 valueOf(String str) {
        return (ur9) Enum.valueOf(ur9.class, str);
    }

    public static ur9[] values() {
        return (ur9[]) F.clone();
    }
}
