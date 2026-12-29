package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ql {
    public static final ql D;
    public static final ql E;
    public static final /* synthetic */ ql[] F;

    static {
        ql qlVar = new ql("SHOW_ORIGINAL", 0);
        D = qlVar;
        ql qlVar2 = new ql("SHOW_TRANSLATED", 1);
        E = qlVar2;
        F = new ql[]{qlVar, qlVar2};
    }

    public static ql valueOf(String str) {
        return (ql) Enum.valueOf(ql.class, str);
    }

    public static ql[] values() {
        return (ql[]) F.clone();
    }
}
