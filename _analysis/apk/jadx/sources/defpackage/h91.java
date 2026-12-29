package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class h91 {
    public static final h91 D;
    public static final h91 E;
    public static final /* synthetic */ h91[] F;

    static {
        h91 h91Var = new h91("Real", 0);
        D = h91Var;
        h91 h91Var2 = new h91("Virtual", 1);
        E = h91Var2;
        F = new h91[]{h91Var, h91Var2};
    }

    public static h91 valueOf(String str) {
        return (h91) Enum.valueOf(h91.class, str);
    }

    public static h91[] values() {
        return (h91[]) F.clone();
    }
}
