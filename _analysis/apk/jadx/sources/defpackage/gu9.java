package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gu9 {
    public static final gu9 D;
    public static final /* synthetic */ gu9[] E;

    static {
        gu9 gu9Var = new gu9("Short", 0);
        D = gu9Var;
        E = new gu9[]{gu9Var, new gu9("Long", 1), new gu9("Indefinite", 2)};
    }

    public static gu9 valueOf(String str) {
        return (gu9) Enum.valueOf(gu9.class, str);
    }

    public static gu9[] values() {
        return (gu9[]) E.clone();
    }
}
