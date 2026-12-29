package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pa9 {
    public static final pa9 D;
    public static final /* synthetic */ pa9[] E;

    static {
        pa9 pa9Var = new pa9("Inherit", 0);
        D = pa9Var;
        E = new pa9[]{pa9Var, new pa9("SecureOn", 1), new pa9("SecureOff", 2)};
    }

    public static pa9 valueOf(String str) {
        return (pa9) Enum.valueOf(pa9.class, str);
    }

    public static pa9[] values() {
        return (pa9[]) E.clone();
    }
}
