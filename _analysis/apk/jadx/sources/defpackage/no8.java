package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class no8 {
    public static final no8 D;
    public static final no8 E;
    public static final no8 F;
    public static final /* synthetic */ no8[] G;

    static {
        no8 no8Var = new no8("EMAIL", 0);
        D = no8Var;
        no8 no8Var2 = new no8("CODE", 1);
        E = no8Var2;
        no8 no8Var3 = new no8("SUCCESS", 2);
        F = no8Var3;
        G = new no8[]{no8Var, no8Var2, no8Var3};
    }

    public static no8 valueOf(String str) {
        return (no8) Enum.valueOf(no8.class, str);
    }

    public static no8[] values() {
        return (no8[]) G.clone();
    }
}
