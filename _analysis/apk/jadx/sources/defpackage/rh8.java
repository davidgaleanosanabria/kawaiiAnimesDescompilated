package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rh8 {
    public static final rh8 D;
    public static final /* synthetic */ rh8[] E;

    static {
        rh8 rh8Var = new rh8("DEFAULT", 0);
        D = rh8Var;
        E = new rh8[]{rh8Var, new rh8("SIGNED", 1), new rh8("FIXED", 2)};
    }

    public static rh8 valueOf(String str) {
        return (rh8) Enum.valueOf(rh8.class, str);
    }

    public static rh8[] values() {
        return (rh8[]) E.clone();
    }
}
