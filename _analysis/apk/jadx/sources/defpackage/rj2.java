package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rj2 {
    public static final rj2 D;
    public static final rj2 E;
    public static final /* synthetic */ rj2[] F;

    static {
        rj2 rj2Var = new rj2("SPEED", 0);
        D = rj2Var;
        rj2 rj2Var2 = new rj2("ANIME_4K", 1);
        E = rj2Var2;
        F = new rj2[]{rj2Var, rj2Var2};
    }

    public static rj2 valueOf(String str) {
        return (rj2) Enum.valueOf(rj2.class, str);
    }

    public static rj2[] values() {
        return (rj2[]) F.clone();
    }
}
