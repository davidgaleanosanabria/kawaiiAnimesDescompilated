package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class gt5 {
    public static final gt5 D;
    public static final gt5 E;
    public static final gt5 F;
    public static final /* synthetic */ gt5[] G;

    static {
        gt5 gt5Var = new gt5("INVARIANT", 0);
        D = gt5Var;
        gt5 gt5Var2 = new gt5("IN", 1);
        E = gt5Var2;
        gt5 gt5Var3 = new gt5("OUT", 2);
        F = gt5Var3;
        G = new gt5[]{gt5Var, gt5Var2, gt5Var3};
    }

    public static gt5 valueOf(String str) {
        return (gt5) Enum.valueOf(gt5.class, str);
    }

    public static gt5[] values() {
        return (gt5[]) G.clone();
    }
}
