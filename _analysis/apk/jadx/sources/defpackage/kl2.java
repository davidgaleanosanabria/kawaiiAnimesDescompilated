package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kl2 {
    public static final kl2 D;
    public static final kl2 E;
    public static final kl2 F;
    public static final kl2 G;
    public static final /* synthetic */ kl2[] H;

    static {
        kl2 kl2Var = new kl2("DEFAULT", 0);
        D = kl2Var;
        kl2 kl2Var2 = new kl2("LAZY", 1);
        E = kl2Var2;
        kl2 kl2Var3 = new kl2("ATOMIC", 2);
        F = kl2Var3;
        kl2 kl2Var4 = new kl2("UNDISPATCHED", 3);
        G = kl2Var4;
        H = new kl2[]{kl2Var, kl2Var2, kl2Var3, kl2Var4};
    }

    public static kl2 valueOf(String str) {
        return (kl2) Enum.valueOf(kl2.class, str);
    }

    public static kl2[] values() {
        return (kl2[]) H.clone();
    }
}
