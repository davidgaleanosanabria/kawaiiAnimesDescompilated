package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i69 {
    public static final i69 D;
    public static final i69 E;
    public static final i69 F;
    public static final /* synthetic */ i69[] G;

    static {
        i69 i69Var = new i69("NETWORK_UNMETERED", 0);
        D = i69Var;
        i69 i69Var2 = new i69("DEVICE_IDLE", 1);
        E = i69Var2;
        i69 i69Var3 = new i69("DEVICE_CHARGING", 2);
        F = i69Var3;
        G = new i69[]{i69Var, i69Var2, i69Var3};
    }

    public static i69 valueOf(String str) {
        return (i69) Enum.valueOf(i69.class, str);
    }

    public static i69[] values() {
        return (i69[]) G.clone();
    }
}
