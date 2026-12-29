package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kn1 {
    public static final kn1 D;
    public static final /* synthetic */ kn1[] E;

    static {
        kn1 kn1Var = new kn1("Verified", 0);
        D = kn1Var;
        E = new kn1[]{kn1Var, new kn1("Decoy", 1)};
    }

    public static kn1 valueOf(String str) {
        return (kn1) Enum.valueOf(kn1.class, str);
    }

    public static kn1[] values() {
        return (kn1[]) E.clone();
    }
}
