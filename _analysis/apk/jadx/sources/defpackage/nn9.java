package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class nn9 {
    public static final nn9 D;
    public static final nn9 E;
    public static final nn9 F;
    public static final /* synthetic */ nn9[] G;

    static {
        nn9 nn9Var = new nn9("START", 0);
        D = nn9Var;
        nn9 nn9Var2 = new nn9("STOP", 1);
        E = nn9Var2;
        nn9 nn9Var3 = new nn9("STOP_AND_RESET_REPLAY_CACHE", 2);
        F = nn9Var3;
        G = new nn9[]{nn9Var, nn9Var2, nn9Var3};
    }

    public static nn9 valueOf(String str) {
        return (nn9) Enum.valueOf(nn9.class, str);
    }

    public static nn9[] values() {
        return (nn9[]) G.clone();
    }
}
