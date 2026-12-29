package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pn6 {
    public static final pn6 D;
    public static final pn6 E;
    public static final /* synthetic */ pn6[] F;

    static {
        pn6 pn6Var = new pn6("Width", 0);
        D = pn6Var;
        pn6 pn6Var2 = new pn6("Height", 1);
        E = pn6Var2;
        F = new pn6[]{pn6Var, pn6Var2};
    }

    public static pn6 valueOf(String str) {
        return (pn6) Enum.valueOf(pn6.class, str);
    }

    public static pn6[] values() {
        return (pn6[]) F.clone();
    }
}
