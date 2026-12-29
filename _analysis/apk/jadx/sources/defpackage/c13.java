package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class c13 {
    public static final c13 D;
    public static final /* synthetic */ c13[] E;

    /* JADX INFO: Fake field, exist only in values array */
    c13 EF0;

    static {
        c13 c13Var = new c13("WARNING", 0);
        c13 c13Var2 = new c13("ERROR", 1);
        D = c13Var2;
        E = new c13[]{c13Var, c13Var2, new c13("HIDDEN", 2)};
    }

    public static c13 valueOf(String str) {
        return (c13) Enum.valueOf(c13.class, str);
    }

    public static c13[] values() {
        return (c13[]) E.clone();
    }
}
