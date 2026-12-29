package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i8 {
    public static final i8 D;
    public static final i8 E;
    public static final i8 F;
    public static final i8 G;
    public static final i8 H;
    public static final i8 I;
    public static final /* synthetic */ i8[] J;

    static {
        i8 i8Var = new i8("CHECKING_CONNECTION", 0);
        D = i8Var;
        i8 i8Var2 = new i8("PREPARING", 1);
        E = i8Var2;
        i8 i8Var3 = new i8("LOADING", 2);
        F = i8Var3;
        i8 i8Var4 = new i8("READY", 3);
        G = i8Var4;
        i8 i8Var5 = new i8("OPENING", 4);
        H = i8Var5;
        i8 i8Var6 = new i8("SHOWING", 5);
        I = i8Var6;
        J = new i8[]{i8Var, i8Var2, i8Var3, i8Var4, i8Var5, i8Var6};
    }

    public static i8 valueOf(String str) {
        return (i8) Enum.valueOf(i8.class, str);
    }

    public static i8[] values() {
        return (i8[]) J.clone();
    }
}
