package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pw8 {
    public static final pw8 D;
    public static final pw8 E;
    public static final /* synthetic */ pw8[] F;

    static {
        pw8 pw8Var = new pw8("SOURCE_ROWS_MUST_EXIST", 0);
        D = pw8Var;
        pw8 pw8Var2 = new pw8("NOT_APPLICABLE", 1);
        E = pw8Var2;
        F = new pw8[]{pw8Var, pw8Var2};
    }

    public static pw8 valueOf(String str) {
        return (pw8) Enum.valueOf(pw8.class, str);
    }

    public static pw8[] values() {
        return (pw8[]) F.clone();
    }
}
