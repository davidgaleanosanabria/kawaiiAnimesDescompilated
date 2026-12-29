package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class aa4 {
    public static final aa4 D;
    public static final aa4 E;
    public static final aa4 F;
    public static final /* synthetic */ aa4[] G;

    static {
        aa4 aa4Var = new aa4("Active", 0);
        D = aa4Var;
        aa4 aa4Var2 = new aa4("ActiveParent", 1);
        E = aa4Var2;
        aa4 aa4Var3 = new aa4("Captured", 2);
        aa4 aa4Var4 = new aa4("Inactive", 3);
        F = aa4Var4;
        G = new aa4[]{aa4Var, aa4Var2, aa4Var3, aa4Var4};
    }

    public static aa4 valueOf(String str) {
        return (aa4) Enum.valueOf(aa4.class, str);
    }

    public static aa4[] values() {
        return (aa4[]) G.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        z02.a();
        return false;
    }

    public final boolean b() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                z02.a();
                return false;
            }
        }
        return true;
    }
}
