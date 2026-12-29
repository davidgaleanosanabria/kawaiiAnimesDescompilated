package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class f8 {
    public static final f8 D;
    public static final f8 E;
    public static final f8 F;
    public static final f8 G;
    public static final /* synthetic */ f8[] H;

    static {
        f8 f8Var = new f8("LOAD", 0);
        D = f8Var;
        f8 f8Var2 = new f8("SHOW", 1);
        E = f8Var2;
        f8 f8Var3 = new f8("SKIPPED", 2);
        F = f8Var3;
        f8 f8Var4 = new f8("BUSY", 3);
        G = f8Var4;
        H = new f8[]{f8Var, f8Var2, f8Var3, f8Var4};
    }

    public static f8 valueOf(String str) {
        return (f8) Enum.valueOf(f8.class, str);
    }

    public static f8[] values() {
        return (f8[]) H.clone();
    }
}
