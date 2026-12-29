package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m18 {
    public static final m18 D;
    public static final m18 E;
    public static final m18 F;
    public static final m18 G;
    public static final /* synthetic */ m18[] H;

    static {
        m18 m18Var = new m18("IDLE", 0);
        D = m18Var;
        m18 m18Var2 = new m18("LOADING", 1);
        E = m18Var2;
        m18 m18Var3 = new m18("SHOWING", 2);
        F = m18Var3;
        m18 m18Var4 = new m18("DONE", 3);
        G = m18Var4;
        H = new m18[]{m18Var, m18Var2, m18Var3, m18Var4};
    }

    public static m18 valueOf(String str) {
        return (m18) Enum.valueOf(m18.class, str);
    }

    public static m18[] values() {
        return (m18[]) H.clone();
    }
}
