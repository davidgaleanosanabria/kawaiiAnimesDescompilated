package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class mx8 {
    public static final mx8 D;
    public static final /* synthetic */ mx8[] E;

    static {
        mx8 mx8Var = new mx8("MustUse", 0);
        D = mx8Var;
        E = new mx8[]{mx8Var, new mx8("ExplicitlyIgnorable", 1), new mx8("Unspecified", 2)};
    }

    public static mx8 valueOf(String str) {
        return (mx8) Enum.valueOf(mx8.class, str);
    }

    public static mx8[] values() {
        return (mx8[]) E.clone();
    }
}
