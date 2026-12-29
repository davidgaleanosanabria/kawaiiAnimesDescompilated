package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class t90 {
    public static final t90 D;
    public static final t90 E;
    public static final /* synthetic */ t90[] F;

    static {
        t90 t90Var = new t90("JAVA", 0);
        D = t90Var;
        t90 t90Var2 = new t90("KOTLIN", 1);
        E = t90Var2;
        F = new t90[]{t90Var, t90Var2};
    }

    public static t90 valueOf(String str) {
        return (t90) Enum.valueOf(t90.class, str);
    }

    public static t90[] values() {
        return (t90[]) F.clone();
    }
}
