package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nm4 {
    public static final nm4 D;
    public static final nm4 E;
    public static final nm4 F;
    public static final /* synthetic */ nm4[] G;

    static {
        nm4 nm4Var = new nm4("Cursor", 0);
        D = nm4Var;
        nm4 nm4Var2 = new nm4("SelectionStart", 1);
        E = nm4Var2;
        nm4 nm4Var3 = new nm4("SelectionEnd", 2);
        F = nm4Var3;
        G = new nm4[]{nm4Var, nm4Var2, nm4Var3};
    }

    public static nm4 valueOf(String str) {
        return (nm4) Enum.valueOf(nm4.class, str);
    }

    public static nm4[] values() {
        return (nm4[]) G.clone();
    }
}
