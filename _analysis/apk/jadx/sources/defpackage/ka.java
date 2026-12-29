package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ka {
    public static final ka D;
    public static final /* synthetic */ ka[] E;

    static {
        ka kaVar = new ka("AUTOMATIC_COLLECTION", 0);
        D = kaVar;
        E = new ka[]{kaVar};
    }

    public static ka valueOf(String str) {
        return (ka) Enum.valueOf(ka.class, str);
    }

    public static ka[] values() {
        return (ka[]) E.clone();
    }
}
