package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uv7 {
    public static final uv7 D;
    public static final uv7 E;
    public static final uv7 F;
    public static final uv7 G;
    public static final /* synthetic */ uv7[] H;

    static {
        uv7 uv7Var = new uv7("WIFI", 0);
        D = uv7Var;
        uv7 uv7Var2 = new uv7("ETHERNET", 1);
        E = uv7Var2;
        uv7 uv7Var3 = new uv7("MOBILE", 2);
        F = uv7Var3;
        uv7 uv7Var4 = new uv7("UNKNOWN", 3);
        G = uv7Var4;
        H = new uv7[]{uv7Var, uv7Var2, uv7Var3, uv7Var4};
    }

    public static uv7 valueOf(String str) {
        return (uv7) Enum.valueOf(uv7.class, str);
    }

    public static uv7[] values() {
        return (uv7[]) H.clone();
    }
}
