package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jb3 {
    public static final jb3 D;
    public static final jb3 E;
    public static final jb3 F;
    public static final jb3 G;
    public static final /* synthetic */ jb3[] H;

    static {
        jb3 jb3Var = new jb3("Up", 0);
        D = jb3Var;
        jb3 jb3Var2 = new jb3("Drag", 1);
        E = jb3Var2;
        jb3 jb3Var3 = new jb3("Timeout", 2);
        F = jb3Var3;
        jb3 jb3Var4 = new jb3("Cancel", 3);
        G = jb3Var4;
        H = new jb3[]{jb3Var, jb3Var2, jb3Var3, jb3Var4};
    }

    public static jb3 valueOf(String str) {
        return (jb3) Enum.valueOf(jb3.class, str);
    }

    public static jb3[] values() {
        return (jb3[]) H.clone();
    }
}
