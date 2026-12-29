package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dk1 {
    public static final dk1 D;
    public static final /* synthetic */ dk1[] E;

    static {
        dk1 dk1Var = new dk1("FOR_SUBTYPING", 0);
        D = dk1Var;
        E = new dk1[]{dk1Var, new dk1("FOR_INCORPORATION", 1), new dk1("FROM_EXPRESSION", 2)};
    }

    public static dk1 valueOf(String str) {
        return (dk1) Enum.valueOf(dk1.class, str);
    }

    public static dk1[] values() {
        return (dk1[]) E.clone();
    }
}
