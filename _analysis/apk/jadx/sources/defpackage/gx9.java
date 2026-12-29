package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gx9 {
    public static final gx9 D;
    public static final gx9 E;
    public static final gx9 F;
    public static final gx9 G;
    public static final gx9 H;
    public static final gx9 I;
    public static final gx9 J;
    public static final gx9 K;
    public static final gx9 L;
    public static final gx9 M;
    public static final /* synthetic */ gx9[] N;
    public static final /* synthetic */ wo3 O;

    static {
        gx9 gx9Var = new gx9("NAME_ASC", 0);
        D = gx9Var;
        gx9 gx9Var2 = new gx9("NAME_DESC", 1);
        E = gx9Var2;
        gx9 gx9Var3 = new gx9("RECENT_FIRST", 2);
        F = gx9Var3;
        gx9 gx9Var4 = new gx9("OLDEST_FIRST", 3);
        G = gx9Var4;
        gx9 gx9Var5 = new gx9("RATING_DESC", 4);
        H = gx9Var5;
        gx9 gx9Var6 = new gx9("RATING_ASC", 5);
        I = gx9Var6;
        gx9 gx9Var7 = new gx9("VIEWS_DESC", 6);
        J = gx9Var7;
        gx9 gx9Var8 = new gx9("VIEWS_ASC", 7);
        K = gx9Var8;
        gx9 gx9Var9 = new gx9("EPISODES_DESC", 8);
        L = gx9Var9;
        gx9 gx9Var10 = new gx9("EPISODES_ASC", 9);
        M = gx9Var10;
        gx9[] gx9VarArr = {gx9Var, gx9Var2, gx9Var3, gx9Var4, gx9Var5, gx9Var6, gx9Var7, gx9Var8, gx9Var9, gx9Var10};
        N = gx9VarArr;
        O = new wo3(gx9VarArr);
    }

    public static gx9 valueOf(String str) {
        return (gx9) Enum.valueOf(gx9.class, str);
    }

    public static gx9[] values() {
        return (gx9[]) N.clone();
    }
}
