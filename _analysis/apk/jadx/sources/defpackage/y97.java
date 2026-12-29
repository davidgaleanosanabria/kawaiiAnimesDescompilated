package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y97 {
    public static final y97 D;
    public static final y97 E;
    public static final /* synthetic */ y97[] F;

    static {
        y97 y97Var = new y97("SPLASH", 0);
        D = y97Var;
        y97 y97Var2 = new y97("VIDEO", 1);
        E = y97Var2;
        F = new y97[]{y97Var, y97Var2};
    }

    public static y97 valueOf(String str) {
        return (y97) Enum.valueOf(y97.class, str);
    }

    public static y97[] values() {
        return (y97[]) F.clone();
    }
}
