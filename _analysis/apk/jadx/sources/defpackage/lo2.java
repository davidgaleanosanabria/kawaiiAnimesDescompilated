package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class lo2 {
    public static final lo2 D;
    public static final lo2 E;
    public static final lo2 F;
    public static final lo2 G;
    public static final lo2 H;
    public static final /* synthetic */ lo2[] I;

    static {
        lo2 lo2Var = new lo2("CRONET_SOURCE_UNSPECIFIED", 0);
        D = lo2Var;
        lo2 lo2Var2 = new lo2("CRONET_SOURCE_STATICALLY_LINKED", 1);
        E = lo2Var2;
        lo2 lo2Var3 = new lo2("CRONET_SOURCE_PLAY_SERVICES", 2);
        F = lo2Var3;
        lo2 lo2Var4 = new lo2("CRONET_SOURCE_FALLBACK", 3);
        G = lo2Var4;
        lo2 lo2Var5 = new lo2("CRONET_SOURCE_PLATFORM", 4);
        H = lo2Var5;
        I = new lo2[]{lo2Var, lo2Var2, lo2Var3, lo2Var4, lo2Var5, new lo2("CRONET_SOURCE_FAKE", 5)};
    }

    public static lo2 valueOf(String str) {
        return (lo2) Enum.valueOf(lo2.class, str);
    }

    public static lo2[] values() {
        return (lo2[]) I.clone();
    }
}
