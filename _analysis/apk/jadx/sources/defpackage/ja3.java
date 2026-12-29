package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ja3 {
    public static final ja3 D;
    public static final ja3 E;
    public static final /* synthetic */ ja3[] F;

    static {
        ja3 ja3Var = new ja3("noQuirks", 0);
        D = ja3Var;
        ja3 ja3Var2 = new ja3("quirks", 1);
        E = ja3Var2;
        F = new ja3[]{ja3Var, ja3Var2, new ja3("limitedQuirks", 2)};
    }

    public static ja3 valueOf(String str) {
        return (ja3) Enum.valueOf(ja3.class, str);
    }

    public static ja3[] values() {
        return (ja3[]) F.clone();
    }
}
