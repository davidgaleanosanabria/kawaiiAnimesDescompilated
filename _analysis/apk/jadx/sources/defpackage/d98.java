package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class d98 {
    public static final d98 D;
    public static final d98 E;
    public static final d98 F;
    public static final /* synthetic */ d98[] G;

    static {
        d98 d98Var = new d98("DEFAULT", 0);
        D = d98Var;
        d98 d98Var2 = new d98("VERY_LOW", 1);
        E = d98Var2;
        d98 d98Var3 = new d98("HIGHEST", 2);
        F = d98Var3;
        G = new d98[]{d98Var, d98Var2, d98Var3};
    }

    public static d98 valueOf(String str) {
        return (d98) Enum.valueOf(d98.class, str);
    }

    public static d98[] values() {
        return (d98[]) G.clone();
    }
}
