package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class l17 {
    public static final l17 D;
    public static final l17 E;
    public static final /* synthetic */ l17[] F;

    static {
        l17 l17Var = new l17("READ_ONLY", 0);
        D = l17Var;
        l17 l17Var2 = new l17("MUTABLE", 1);
        E = l17Var2;
        F = new l17[]{l17Var, l17Var2};
    }

    public static l17 valueOf(String str) {
        return (l17) Enum.valueOf(l17.class, str);
    }

    public static l17[] values() {
        return (l17[]) F.clone();
    }
}
