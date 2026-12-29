package defpackage;

import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kj9 {
    public static final kj9 D;
    public static final kj9 E;
    public static final kj9 F;
    public static final kj9 G;
    public static final /* synthetic */ kj9[] H;

    static {
        kj9 kj9Var = new kj9("STORED", 0);
        D = kj9Var;
        kj9 kj9Var2 = new kj9("ARRIVED", 1);
        E = kj9Var2;
        kj9 kj9Var3 = new kj9("INIT_FINISHED", 2);
        F = kj9Var3;
        kj9 kj9Var4 = new kj9("DEADLINE", 3);
        G = kj9Var4;
        H = new kj9[]{kj9Var, kj9Var2, kj9Var3, kj9Var4};
    }

    public static kj9 valueOf(String str) {
        return (kj9) Enum.valueOf(kj9.class, str);
    }

    public static kj9[] values() {
        return (kj9[]) H.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        String strName = name();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        return lowerCase;
    }
}
