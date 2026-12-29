package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qr5 {
    public static final qr5 D;
    public static final qr5 E;
    public static final qr5 F;
    public static final /* synthetic */ qr5[] G;

    static {
        qr5 qr5Var = new qr5("Singleton", 0);
        D = qr5Var;
        qr5 qr5Var2 = new qr5("Factory", 1);
        E = qr5Var2;
        qr5 qr5Var3 = new qr5("Scoped", 2);
        F = qr5Var3;
        G = new qr5[]{qr5Var, qr5Var2, qr5Var3};
    }

    public static qr5 valueOf(String str) {
        return (qr5) Enum.valueOf(qr5.class, str);
    }

    public static qr5[] values() {
        return (qr5[]) G.clone();
    }
}
