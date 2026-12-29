package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ag1 {
    public static final ag1 D;
    public static final ag1 E;
    public static final ag1 F;
    public static final ag1 G;
    public static final ag1 H;
    public static final ag1 I;
    public static final /* synthetic */ ag1[] J;

    /* JADX INFO: Fake field, exist only in values array */
    ag1 EF1;

    static {
        ag1 ag1Var = new ag1("FILE_IO_CREATE", 0);
        ag1 ag1Var2 = new ag1("FILE_IO_ERROR", 1);
        D = ag1Var2;
        ag1 ag1Var3 = new ag1("FILE_NOT_FOUND", 2);
        E = ag1Var3;
        ag1 ag1Var4 = new ag1("FILE_ALREADY_CACHING", 3);
        ag1 ag1Var5 = new ag1("NOT_CACHING", 4);
        ag1 ag1Var6 = new ag1("JSON_ERROR", 5);
        ag1 ag1Var7 = new ag1("NO_INTERNET", 6);
        ag1 ag1Var8 = new ag1("MALFORMED_URL", 7);
        F = ag1Var8;
        ag1 ag1Var9 = new ag1("NETWORK_ERROR", 8);
        G = ag1Var9;
        ag1 ag1Var10 = new ag1("ILLEGAL_STATE", 9);
        ag1 ag1Var11 = new ag1("INVALID_ARGUMENT", 10);
        ag1 ag1Var12 = new ag1("UNSUPPORTED_ENCODING", 11);
        ag1 ag1Var13 = new ag1("FILE_STATE_WRONG", 12);
        H = ag1Var13;
        ag1 ag1Var14 = new ag1("CACHE_DIRECTORY_NULL", 13);
        I = ag1Var14;
        J = new ag1[]{ag1Var, ag1Var2, ag1Var3, ag1Var4, ag1Var5, ag1Var6, ag1Var7, ag1Var8, ag1Var9, ag1Var10, ag1Var11, ag1Var12, ag1Var13, ag1Var14, new ag1("CACHE_DIRECTORY_TYPE_NULL", 14), new ag1("CACHE_DIRECTORY_EXISTS", 15), new ag1("CACHE_DIRECTORY_DOESNT_EXIST", 16), new ag1("UNKNOWN_ERROR", 17)};
    }

    public static ag1 valueOf(String str) {
        return (ag1) Enum.valueOf(ag1.class, str);
    }

    public static ag1[] values() {
        return (ag1[]) J.clone();
    }
}
