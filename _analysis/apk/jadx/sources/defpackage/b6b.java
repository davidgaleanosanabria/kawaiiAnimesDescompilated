package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class b6b {
    public static final b6b D;
    public static final b6b E;
    public static final b6b F;
    public static final /* synthetic */ b6b[] G;

    static {
        b6b b6bVar = new b6b("FLEXIBLE_LOWER", 0);
        D = b6bVar;
        b6b b6bVar2 = new b6b("FLEXIBLE_UPPER", 1);
        E = b6bVar2;
        b6b b6bVar3 = new b6b("INFLEXIBLE", 2);
        F = b6bVar3;
        G = new b6b[]{b6bVar, b6bVar2, b6bVar3};
    }

    public static b6b valueOf(String str) {
        return (b6b) Enum.valueOf(b6b.class, str);
    }

    public static b6b[] values() {
        return (b6b[]) G.clone();
    }
}
