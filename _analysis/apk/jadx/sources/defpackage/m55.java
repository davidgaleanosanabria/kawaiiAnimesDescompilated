package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m55 {
    public static final m55 D;
    public static final m55 E;
    public static final m55 F;
    public static final /* synthetic */ m55[] G;

    static {
        m55 m55Var = new m55("Yes", 0);
        D = m55Var;
        m55 m55Var2 = new m55("No", 1);
        E = m55Var2;
        m55 m55Var3 = new m55("NotInitialized", 2);
        F = m55Var3;
        G = new m55[]{m55Var, m55Var2, m55Var3};
    }

    public static m55 valueOf(String str) {
        return (m55) Enum.valueOf(m55.class, str);
    }

    public static m55[] values() {
        return (m55[]) G.clone();
    }
}
