package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dl8 {
    public static final dl8 D;
    public static final dl8 E;
    public static final dl8 F;
    public static final /* synthetic */ dl8[] G;

    static {
        dl8 dl8Var = new dl8("ENDTHUMB", 0);
        D = dl8Var;
        dl8 dl8Var2 = new dl8("STARTTHUMB", 1);
        E = dl8Var2;
        dl8 dl8Var3 = new dl8("TRACK", 2);
        F = dl8Var3;
        G = new dl8[]{dl8Var, dl8Var2, dl8Var3};
    }

    public static dl8 valueOf(String str) {
        return (dl8) Enum.valueOf(dl8.class, str);
    }

    public static dl8[] values() {
        return (dl8[]) G.clone();
    }
}
