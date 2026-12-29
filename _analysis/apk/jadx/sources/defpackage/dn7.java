package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dn7 {
    public static final dn7 D;
    public static final dn7 E;
    public static final /* synthetic */ dn7[] F;

    static {
        dn7 dn7Var = new dn7("RENDER_OVERRIDE", 0);
        D = dn7Var;
        dn7 dn7Var2 = new dn7("RENDER_OPEN", 1);
        E = dn7Var2;
        F = new dn7[]{dn7Var, dn7Var2, new dn7("RENDER_OPEN_OVERRIDE", 2)};
    }

    public static dn7 valueOf(String str) {
        return (dn7) Enum.valueOf(dn7.class, str);
    }

    public static dn7[] values() {
        return (dn7[]) F.clone();
    }
}
