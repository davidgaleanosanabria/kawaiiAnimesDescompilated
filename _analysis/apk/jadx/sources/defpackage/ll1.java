package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ll1 {
    public static final ll1 D;
    public static final ll1 E;
    public static final /* synthetic */ ll1[] F;

    static {
        ll1 ll1Var = new ll1("CHROMECAST", 0);
        D = ll1Var;
        ll1 ll1Var2 = new ll1("DLNA", 1);
        E = ll1Var2;
        F = new ll1[]{ll1Var, ll1Var2};
    }

    public static ll1 valueOf(String str) {
        return (ll1) Enum.valueOf(ll1.class, str);
    }

    public static ll1[] values() {
        return (ll1[]) F.clone();
    }
}
