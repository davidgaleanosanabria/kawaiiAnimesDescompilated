package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class soa {
    public static final soa D;
    public static final soa E;
    public static final soa F;
    public static final /* synthetic */ soa[] G;

    static {
        soa soaVar = new soa("On", 0);
        D = soaVar;
        soa soaVar2 = new soa("Off", 1);
        E = soaVar2;
        soa soaVar3 = new soa("Indeterminate", 2);
        F = soaVar3;
        G = new soa[]{soaVar, soaVar2, soaVar3};
    }

    public static soa valueOf(String str) {
        return (soa) Enum.valueOf(soa.class, str);
    }

    public static soa[] values() {
        return (soa[]) G.clone();
    }
}
