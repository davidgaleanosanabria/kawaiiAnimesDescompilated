package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b60 {
    public static final b60 D;
    public static final b60 E;
    public static final /* synthetic */ b60[] F;

    static {
        b60 b60Var = new b60("BoundReached", 0);
        D = b60Var;
        b60 b60Var2 = new b60("Finished", 1);
        E = b60Var2;
        F = new b60[]{b60Var, b60Var2};
    }

    public static b60 valueOf(String str) {
        return (b60) Enum.valueOf(b60.class, str);
    }

    public static b60[] values() {
        return (b60[]) F.clone();
    }
}
