package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cma {
    public static final cma D;
    public static final cma E;
    public static final cma F;
    public static final /* synthetic */ cma[] G;

    static {
        cma cmaVar = new cma("None", 0);
        D = cmaVar;
        cma cmaVar2 = new cma("Cursor", 1);
        E = cmaVar2;
        cma cmaVar3 = new cma("Selection", 2);
        F = cmaVar3;
        G = new cma[]{cmaVar, cmaVar2, cmaVar3};
    }

    public static cma valueOf(String str) {
        return (cma) Enum.valueOf(cma.class, str);
    }

    public static cma[] values() {
        return (cma[]) G.clone();
    }
}
