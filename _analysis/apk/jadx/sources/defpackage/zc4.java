package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zc4 {
    public static final zc4 D;
    public static final zc4 E;
    public static final zc4 F;
    public static final zc4 G;
    public static final zc4 H;
    public static final /* synthetic */ zc4[] I;

    static {
        zc4 zc4Var = new zc4("ON_CONFIGURE", 0);
        D = zc4Var;
        zc4 zc4Var2 = new zc4("ON_CREATE", 1);
        E = zc4Var2;
        zc4 zc4Var3 = new zc4("ON_UPGRADE", 2);
        F = zc4Var3;
        zc4 zc4Var4 = new zc4("ON_DOWNGRADE", 3);
        G = zc4Var4;
        zc4 zc4Var5 = new zc4("ON_OPEN", 4);
        H = zc4Var5;
        I = new zc4[]{zc4Var, zc4Var2, zc4Var3, zc4Var4, zc4Var5};
    }

    public static zc4 valueOf(String str) {
        return (zc4) Enum.valueOf(zc4.class, str);
    }

    public static zc4[] values() {
        return (zc4[]) I.clone();
    }
}
