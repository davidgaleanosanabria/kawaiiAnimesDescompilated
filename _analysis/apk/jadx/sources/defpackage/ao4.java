package defpackage;

import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ao4 {
    public static final ao4 D;
    public static final ao4 E;
    public static final ao4 F;
    public static final /* synthetic */ ao4[] G;

    static {
        ao4 ao4Var = new ao4("FULL", 0);
        D = ao4Var;
        ao4 ao4Var2 = new ao4("INIT", 1);
        E = ao4Var2;
        ao4 ao4Var3 = new ao4("LIMITED", 2);
        F = ao4Var3;
        G = new ao4[]{ao4Var, ao4Var2, ao4Var3};
    }

    public static ao4 valueOf(String str) {
        return (ao4) Enum.valueOf(ao4.class, str);
    }

    public static ao4[] values() {
        return (ao4[]) G.clone();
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
