package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class srb {
    public static final srb D;
    public static final srb E;
    public static final /* synthetic */ srb[] F;

    static {
        srb srbVar = new srb("Start", 0);
        D = srbVar;
        srb srbVar2 = new srb("End", 1);
        E = srbVar2;
        F = new srb[]{srbVar, srbVar2};
    }

    public static srb valueOf(String str) {
        return (srb) Enum.valueOf(srb.class, str);
    }

    public static srb[] values() {
        return (srb[]) F.clone();
    }
}
