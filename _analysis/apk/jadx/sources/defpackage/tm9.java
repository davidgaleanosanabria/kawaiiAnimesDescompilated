package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tm9 {
    public static final tm9 D;
    public static final tm9 E;
    public static final /* synthetic */ tm9[] F;

    static {
        tm9 tm9Var = new tm9("GENERAL", 0);
        D = tm9Var;
        tm9 tm9Var2 = new tm9("FALLBACK", 1);
        E = tm9Var2;
        F = new tm9[]{tm9Var, tm9Var2};
    }

    public static tm9 valueOf(String str) {
        return (tm9) Enum.valueOf(tm9.class, str);
    }

    public static tm9[] values() {
        return (tm9[]) F.clone();
    }
}
