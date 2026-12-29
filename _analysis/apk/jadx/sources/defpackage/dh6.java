package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dh6 {
    public static final dh6 D;
    public static final dh6 E;
    public static final /* synthetic */ dh6[] F;

    static {
        dh6 dh6Var = new dh6("USER_INITIATED", 0);
        D = dh6Var;
        dh6 dh6Var2 = new dh6("SESSION_EXPIRED", 1);
        E = dh6Var2;
        F = new dh6[]{dh6Var, dh6Var2};
    }

    public static dh6 valueOf(String str) {
        return (dh6) Enum.valueOf(dh6.class, str);
    }

    public static dh6[] values() {
        return (dh6[]) F.clone();
    }
}
