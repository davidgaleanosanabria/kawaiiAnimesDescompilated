package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s48 {
    public static final s48 D;
    public static final s48 E;
    public static final /* synthetic */ s48[] F;

    static {
        s48 s48Var = new s48("EXACT", 0);
        D = s48Var;
        s48 s48Var2 = new s48("INEXACT", 1);
        E = s48Var2;
        F = new s48[]{s48Var, s48Var2};
    }

    public static s48 valueOf(String str) {
        return (s48) Enum.valueOf(s48.class, str);
    }

    public static s48[] values() {
        return (s48[]) F.clone();
    }
}
