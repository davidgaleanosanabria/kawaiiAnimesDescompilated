package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sl7 {
    public static final sl7 D;
    public static final sl7 E;
    public static final /* synthetic */ sl7[] F;

    static {
        sl7 sl7Var = new sl7("Vertical", 0);
        D = sl7Var;
        sl7 sl7Var2 = new sl7("Horizontal", 1);
        E = sl7Var2;
        F = new sl7[]{sl7Var, sl7Var2};
    }

    public static sl7 valueOf(String str) {
        return (sl7) Enum.valueOf(sl7.class, str);
    }

    public static sl7[] values() {
        return (sl7[]) F.clone();
    }
}
