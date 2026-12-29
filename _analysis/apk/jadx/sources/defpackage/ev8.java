package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ev8 {
    public static final ev8 D;
    public static final ev8 E;
    public static final /* synthetic */ ev8[] F;

    static {
        ev8 ev8Var = new ev8("Ltr", 0);
        D = ev8Var;
        ev8 ev8Var2 = new ev8("Rtl", 1);
        E = ev8Var2;
        F = new ev8[]{ev8Var, ev8Var2};
    }

    public static ev8 valueOf(String str) {
        return (ev8) Enum.valueOf(ev8.class, str);
    }

    public static ev8[] values() {
        return (ev8[]) F.clone();
    }
}
