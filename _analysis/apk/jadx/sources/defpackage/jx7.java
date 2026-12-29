package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jx7 {
    public static final jx7 D;
    public static final jx7 E;
    public static final /* synthetic */ jx7[] F;

    static {
        jx7 jx7Var = new jx7("IDLE", 0);
        D = jx7Var;
        jx7 jx7Var2 = new jx7("MAXIMUM", 1);
        E = jx7Var2;
        F = new jx7[]{jx7Var, jx7Var2};
    }

    public static jx7 valueOf(String str) {
        return (jx7) Enum.valueOf(jx7.class, str);
    }

    public static jx7[] values() {
        return (jx7[]) F.clone();
    }
}
