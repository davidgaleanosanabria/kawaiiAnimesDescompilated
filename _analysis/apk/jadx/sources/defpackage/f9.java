package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class f9 {
    public static final f9 D;
    public static final f9 E;
    public static final /* synthetic */ f9[] F;

    static {
        f9 f9Var = new f9("EPISODE", 0);
        D = f9Var;
        f9 f9Var2 = new f9("POINTS", 1);
        E = f9Var2;
        F = new f9[]{f9Var, f9Var2};
    }

    public static f9 valueOf(String str) {
        return (f9) Enum.valueOf(f9.class, str);
    }

    public static f9[] values() {
        return (f9[]) F.clone();
    }
}
