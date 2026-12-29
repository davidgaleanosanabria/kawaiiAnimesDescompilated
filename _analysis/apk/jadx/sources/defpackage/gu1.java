package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gu1 {
    public static final gu1 D;
    public static final gu1 E;
    public static final /* synthetic */ gu1[] F;

    static {
        gu1 gu1Var = new gu1("CHRISTMAS", 0);
        D = gu1Var;
        gu1 gu1Var2 = new gu1("NEW_YEAR", 1);
        E = gu1Var2;
        F = new gu1[]{gu1Var, gu1Var2};
    }

    public static gu1 valueOf(String str) {
        return (gu1) Enum.valueOf(gu1.class, str);
    }

    public static gu1[] values() {
        return (gu1[]) F.clone();
    }
}
