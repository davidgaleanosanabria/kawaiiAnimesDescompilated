package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c18 {
    public static final c18 D;
    public static final c18 E;
    public static final /* synthetic */ c18[] F;

    static {
        c18 c18Var = new c18("BRIGHTNESS", 0);
        D = c18Var;
        c18 c18Var2 = new c18("VOLUME", 1);
        E = c18Var2;
        F = new c18[]{c18Var, c18Var2};
    }

    public static c18 valueOf(String str) {
        return (c18) Enum.valueOf(c18.class, str);
    }

    public static c18[] values() {
        return (c18[]) F.clone();
    }
}
