package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yw4 {
    public static final yw4 D;
    public static final yw4 E;
    public static final /* synthetic */ yw4[] F;

    static {
        yw4 yw4Var = new yw4("STRICT", 0);
        D = yw4Var;
        yw4 yw4Var2 = new yw4("STREAMING_COMPATIBILITY", 1);
        E = yw4Var2;
        F = new yw4[]{yw4Var, yw4Var2};
    }

    public static yw4 valueOf(String str) {
        return (yw4) Enum.valueOf(yw4.class, str);
    }

    public static yw4[] values() {
        return (yw4[]) F.clone();
    }
}
