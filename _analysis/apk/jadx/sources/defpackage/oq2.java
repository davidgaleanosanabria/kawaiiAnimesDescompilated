package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class oq2 {
    public static final oq2 D;
    public static final oq2 E;
    public static final oq2 F;
    public static final oq2 G;
    public static final /* synthetic */ oq2[] H;

    static {
        oq2 oq2Var = new oq2("MEMORY_CACHE", 0);
        D = oq2Var;
        oq2 oq2Var2 = new oq2("MEMORY", 1);
        E = oq2Var2;
        oq2 oq2Var3 = new oq2("DISK", 2);
        F = oq2Var3;
        oq2 oq2Var4 = new oq2("NETWORK", 3);
        G = oq2Var4;
        H = new oq2[]{oq2Var, oq2Var2, oq2Var3, oq2Var4};
    }

    public static oq2 valueOf(String str) {
        return (oq2) Enum.valueOf(oq2.class, str);
    }

    public static oq2[] values() {
        return (oq2[]) H.clone();
    }
}
