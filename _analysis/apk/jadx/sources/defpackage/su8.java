package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class su8 {
    public static final su8 D;
    public static final su8 E;
    public static final su8 F;
    public static final /* synthetic */ su8[] G;

    static {
        su8 su8Var = new su8("POST", 0);
        D = su8Var;
        su8 su8Var2 = new su8("GET", 1);
        E = su8Var2;
        su8 su8Var3 = new su8("HEAD", 2);
        F = su8Var3;
        G = new su8[]{su8Var, su8Var2, su8Var3};
    }

    public static su8 valueOf(String str) {
        return (su8) Enum.valueOf(su8.class, str);
    }

    public static su8[] values() {
        return (su8[]) G.clone();
    }
}
