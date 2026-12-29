package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v76 {
    public static final v76 D;
    public static final v76 E;
    public static final v76 F;
    public static final v76 G;
    public static final v76 H;
    public static final /* synthetic */ v76[] I;

    static {
        v76 v76Var = new v76("DESTROYED", 0);
        D = v76Var;
        v76 v76Var2 = new v76("INITIALIZED", 1);
        E = v76Var2;
        v76 v76Var3 = new v76("CREATED", 2);
        F = v76Var3;
        v76 v76Var4 = new v76("STARTED", 3);
        G = v76Var4;
        v76 v76Var5 = new v76("RESUMED", 4);
        H = v76Var5;
        I = new v76[]{v76Var, v76Var2, v76Var3, v76Var4, v76Var5};
    }

    public static v76 valueOf(String str) {
        return (v76) Enum.valueOf(v76.class, str);
    }

    public static v76[] values() {
        return (v76[]) I.clone();
    }

    public final boolean a(v76 v76Var) {
        return compareTo(v76Var) >= 0;
    }
}
