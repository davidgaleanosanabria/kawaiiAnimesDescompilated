package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ub7 {
    public static final ub7 D;
    public static final ub7 E;
    public static final ub7 F;
    public static final ub7 G;
    public static final ub7 H;
    public static final ub7 I;
    public static final ub7 J;
    public static final ub7 K;
    public static final /* synthetic */ ub7[] L;

    /* JADX INFO: Fake field, exist only in values array */
    ub7 EF1;

    static {
        ub7 ub7Var = new ub7("FROM_IDE", 0);
        ub7 ub7Var2 = new ub7("FROM_BACKEND", 1);
        ub7 ub7Var3 = new ub7("FROM_TEST", 2);
        ub7 ub7Var4 = new ub7("FROM_BUILTINS", 3);
        D = ub7Var4;
        ub7 ub7Var5 = new ub7("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        ub7 ub7Var6 = new ub7("WHEN_CHECK_OVERRIDES", 5);
        ub7 ub7Var7 = new ub7("FOR_SCRIPT", 6);
        ub7 ub7Var8 = new ub7("FROM_REFLECTION", 7);
        E = ub7Var8;
        ub7 ub7Var9 = new ub7("WHEN_RESOLVE_DECLARATION", 8);
        ub7 ub7Var10 = new ub7("WHEN_GET_DECLARATION_SCOPE", 9);
        ub7 ub7Var11 = new ub7("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        ub7 ub7Var12 = new ub7("FOR_ALREADY_TRACKED", 11);
        F = ub7Var12;
        ub7 ub7Var13 = new ub7("WHEN_GET_ALL_DESCRIPTORS", 12);
        G = ub7Var13;
        ub7 ub7Var14 = new ub7("WHEN_TYPING", 13);
        ub7 ub7Var15 = new ub7("WHEN_GET_SUPER_MEMBERS", 14);
        H = ub7Var15;
        ub7 ub7Var16 = new ub7("FOR_NON_TRACKED_SCOPE", 15);
        I = ub7Var16;
        ub7 ub7Var17 = new ub7("FROM_SYNTHETIC_SCOPE", 16);
        ub7 ub7Var18 = new ub7("FROM_DESERIALIZATION", 17);
        J = ub7Var18;
        ub7 ub7Var19 = new ub7("FROM_JAVA_LOADER", 18);
        K = ub7Var19;
        L = new ub7[]{ub7Var, ub7Var2, ub7Var3, ub7Var4, ub7Var5, ub7Var6, ub7Var7, ub7Var8, ub7Var9, ub7Var10, ub7Var11, ub7Var12, ub7Var13, ub7Var14, ub7Var15, ub7Var16, ub7Var17, ub7Var18, ub7Var19, new ub7("WHEN_GET_LOCAL_VARIABLE", 19), new ub7("WHEN_FIND_BY_FQNAME", 20), new ub7("WHEN_GET_COMPANION_OBJECT", 21), new ub7("FOR_DEFAULT_IMPORTS", 22)};
    }

    public static ub7 valueOf(String str) {
        return (ub7) Enum.valueOf(ub7.class, str);
    }

    public static ub7[] values() {
        return (ub7[]) L.clone();
    }
}
