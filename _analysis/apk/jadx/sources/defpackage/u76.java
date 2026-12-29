package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u76 {
    private static final /* synthetic */ uo3 $ENTRIES;
    private static final /* synthetic */ u76[] $VALUES;
    public static final s76 Companion;
    public static final u76 ON_ANY;
    public static final u76 ON_CREATE;
    public static final u76 ON_DESTROY;
    public static final u76 ON_PAUSE;
    public static final u76 ON_RESUME;
    public static final u76 ON_START;
    public static final u76 ON_STOP;

    static {
        u76 u76Var = new u76("ON_CREATE", 0);
        ON_CREATE = u76Var;
        u76 u76Var2 = new u76("ON_START", 1);
        ON_START = u76Var2;
        u76 u76Var3 = new u76("ON_RESUME", 2);
        ON_RESUME = u76Var3;
        u76 u76Var4 = new u76("ON_PAUSE", 3);
        ON_PAUSE = u76Var4;
        u76 u76Var5 = new u76("ON_STOP", 4);
        ON_STOP = u76Var5;
        u76 u76Var6 = new u76("ON_DESTROY", 5);
        ON_DESTROY = u76Var6;
        u76 u76Var7 = new u76("ON_ANY", 6);
        ON_ANY = u76Var7;
        u76[] u76VarArr = {u76Var, u76Var2, u76Var3, u76Var4, u76Var5, u76Var6, u76Var7};
        $VALUES = u76VarArr;
        $ENTRIES = new wo3(u76VarArr);
        Companion = new s76();
    }

    public static u76 valueOf(String str) {
        return (u76) Enum.valueOf(u76.class, str);
    }

    public static u76[] values() {
        return (u76[]) $VALUES.clone();
    }

    public final v76 a() {
        switch (t76.a[ordinal()]) {
            case 1:
            case 2:
                return v76.F;
            case 3:
            case 4:
                return v76.G;
            case 5:
                return v76.H;
            case 6:
                return v76.D;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                z02.a();
                return null;
        }
    }
}
