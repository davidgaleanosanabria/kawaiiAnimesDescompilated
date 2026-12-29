package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qx1 {
    public static final qx1 D;
    public static final /* synthetic */ qx1[] E;

    /* JADX INFO: Fake field, exist only in values array */
    qx1 EF0;

    static {
        qx1 qx1Var = new qx1("UNKNOWN", 0);
        qx1 qx1Var2 = new qx1("ANDROID_FIREBASE", 1);
        D = qx1Var2;
        E = new qx1[]{qx1Var, qx1Var2};
    }

    public static qx1 valueOf(String str) {
        return (qx1) Enum.valueOf(qx1.class, str);
    }

    public static qx1[] values() {
        return (qx1[]) E.clone();
    }
}
