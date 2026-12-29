package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ne8 {
    public static final ne8 D;
    public static final ne8 E;
    public static final /* synthetic */ ne8[] F;

    /* JADX INFO: Fake field, exist only in values array */
    ne8 EF0;

    static {
        ne8 ne8Var = new ne8("PRETTY", 0);
        ne8 ne8Var2 = new ne8("DEBUG", 1);
        D = ne8Var2;
        ne8 ne8Var3 = new ne8("NONE", 2);
        E = ne8Var3;
        F = new ne8[]{ne8Var, ne8Var2, ne8Var3};
    }

    public static ne8 valueOf(String str) {
        return (ne8) Enum.valueOf(ne8.class, str);
    }

    public static ne8[] values() {
        return (ne8[]) F.clone();
    }
}
