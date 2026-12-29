package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class on6 {
    public static final on6 D;
    public static final on6 E;
    public static final /* synthetic */ on6[] F;

    static {
        on6 on6Var = new on6("Min", 0);
        D = on6Var;
        on6 on6Var2 = new on6("Max", 1);
        E = on6Var2;
        F = new on6[]{on6Var, on6Var2};
    }

    public static on6 valueOf(String str) {
        return (on6) Enum.valueOf(on6.class, str);
    }

    public static on6[] values() {
        return (on6[]) F.clone();
    }
}
