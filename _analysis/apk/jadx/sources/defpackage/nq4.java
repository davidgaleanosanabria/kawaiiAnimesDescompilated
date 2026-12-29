package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nq4 {
    public static final nq4 D;
    public static final nq4 E;
    public static final nq4 F;
    public static final nq4 G;
    public static final nq4 H;
    public static final /* synthetic */ nq4[] I;

    static {
        nq4 nq4Var = new nq4("PLAYLIST", 0);
        D = nq4Var;
        nq4 nq4Var2 = new nq4("MEDIA", 1);
        E = nq4Var2;
        nq4 nq4Var3 = new nq4("ENCRYPTED_MEDIA", 2);
        F = nq4Var3;
        nq4 nq4Var4 = new nq4("KEY", 3);
        G = nq4Var4;
        nq4 nq4Var5 = new nq4("INIT", 4);
        H = nq4Var5;
        I = new nq4[]{nq4Var, nq4Var2, nq4Var3, nq4Var4, nq4Var5};
    }

    public static nq4 valueOf(String str) {
        return (nq4) Enum.valueOf(nq4.class, str);
    }

    public static nq4[] values() {
        return (nq4[]) I.clone();
    }
}
