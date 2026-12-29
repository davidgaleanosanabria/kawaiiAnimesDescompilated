package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class r81 {
    public static final r81 D;
    public static final r81 E;
    public static final r81 F;
    public static final /* synthetic */ r81[] G;

    static {
        r81 r81Var = new r81("SUSPEND", 0);
        D = r81Var;
        r81 r81Var2 = new r81("DROP_OLDEST", 1);
        E = r81Var2;
        r81 r81Var3 = new r81("DROP_LATEST", 2);
        F = r81Var3;
        G = new r81[]{r81Var, r81Var2, r81Var3};
    }

    public static r81 valueOf(String str) {
        return (r81) Enum.valueOf(r81.class, str);
    }

    public static r81[] values() {
        return (r81[]) G.clone();
    }
}
