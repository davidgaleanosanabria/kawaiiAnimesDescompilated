package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vw6 {
    public static final cg7 D;
    public static final vw6 E;
    public static final vw6 F;
    public static final vw6 G;
    public static final vw6 H;
    public static final /* synthetic */ vw6[] I;

    static {
        vw6 vw6Var = new vw6("FINAL", 0);
        E = vw6Var;
        vw6 vw6Var2 = new vw6("SEALED", 1);
        F = vw6Var2;
        vw6 vw6Var3 = new vw6("OPEN", 2);
        G = vw6Var3;
        vw6 vw6Var4 = new vw6("ABSTRACT", 3);
        H = vw6Var4;
        I = new vw6[]{vw6Var, vw6Var2, vw6Var3, vw6Var4};
        D = new cg7((byte) 14);
    }

    public static vw6 valueOf(String str) {
        return (vw6) Enum.valueOf(vw6.class, str);
    }

    public static vw6[] values() {
        return (vw6[]) I.clone();
    }
}
