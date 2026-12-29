package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yn9 {
    public static final yn9 D;
    public static final yn9 E;
    public static final yn9 F;
    public static final /* synthetic */ yn9[] G;
    public static final /* synthetic */ wo3 H;

    static {
        yn9 yn9Var = new yn9("Hidden", 0);
        D = yn9Var;
        yn9 yn9Var2 = new yn9("Expanded", 1);
        E = yn9Var2;
        yn9 yn9Var3 = new yn9("PartiallyExpanded", 2);
        F = yn9Var3;
        yn9[] yn9VarArr = {yn9Var, yn9Var2, yn9Var3};
        G = yn9VarArr;
        H = new wo3(yn9VarArr);
    }

    public static yn9 valueOf(String str) {
        return (yn9) Enum.valueOf(yn9.class, str);
    }

    public static yn9[] values() {
        return (yn9[]) G.clone();
    }
}
