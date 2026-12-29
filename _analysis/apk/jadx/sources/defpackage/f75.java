package defpackage;

import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class f75 {
    public static final f75 D;
    public static final f75 E;
    public static final f75 F;
    public static final f75 G;
    public static final /* synthetic */ f75[] H;

    static {
        f75 f75Var = new f75("NOT_INITIALIZED", 0);
        D = f75Var;
        f75 f75Var2 = new f75("INITIALIZING", 1);
        E = f75Var2;
        f75 f75Var3 = new f75("INITIALIZED", 2);
        F = f75Var3;
        f75 f75Var4 = new f75("FAILED", 3);
        G = f75Var4;
        H = new f75[]{f75Var, f75Var2, f75Var3, f75Var4};
    }

    public static f75 valueOf(String str) {
        return (f75) Enum.valueOf(f75.class, str);
    }

    public static f75[] values() {
        return (f75[]) H.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        String string = super.toString();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        return lowerCase;
    }
}
