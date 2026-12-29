package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ut8 {
    public static final tt8 D;
    public static final st8 E;
    public static final /* synthetic */ ut8[] F;

    static {
        tt8 tt8Var = new tt8();
        D = tt8Var;
        st8 st8Var = new st8();
        E = st8Var;
        F = new ut8[]{tt8Var, st8Var};
    }

    public static ut8 valueOf(String str) {
        return (ut8) Enum.valueOf(ut8.class, str);
    }

    public static ut8[] values() {
        return (ut8[]) F.clone();
    }

    public String a(String str) {
        return y5a.A0(y5a.A0(str, "<", "&lt;"), ">", "&gt;");
    }
}
