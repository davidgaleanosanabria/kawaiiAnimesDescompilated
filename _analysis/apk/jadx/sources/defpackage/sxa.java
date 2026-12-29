package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sxa {
    public static final sxa D;
    public static final sxa E;
    public static final sxa F;
    public static final sxa G;
    public static final /* synthetic */ sxa[] H;

    static {
        sxa sxaVar = new sxa("SUCCESSFUL", 0);
        D = sxaVar;
        sxa sxaVar2 = new sxa("REREGISTER", 1);
        E = sxaVar2;
        sxa sxaVar3 = new sxa("CANCELLED", 2);
        F = sxaVar3;
        sxa sxaVar4 = new sxa("ALREADY_SELECTED", 3);
        G = sxaVar4;
        H = new sxa[]{sxaVar, sxaVar2, sxaVar3, sxaVar4};
    }

    public static sxa valueOf(String str) {
        return (sxa) Enum.valueOf(sxa.class, str);
    }

    public static sxa[] values() {
        return (sxa[]) H.clone();
    }
}
