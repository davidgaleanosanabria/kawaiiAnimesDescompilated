package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qsb {
    public static final qsb D;
    public static final qsb E;
    public static final /* synthetic */ qsb[] F;

    static {
        qsb qsbVar = new qsb("Collapsed", 0);
        D = qsbVar;
        qsb qsbVar2 = new qsb("Expanded", 1);
        E = qsbVar2;
        F = new qsb[]{qsbVar, qsbVar2};
    }

    public static qsb valueOf(String str) {
        return (qsb) Enum.valueOf(qsb.class, str);
    }

    public static qsb[] values() {
        return (qsb[]) F.clone();
    }
}
