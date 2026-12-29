package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class cz0 {
    public static final /* synthetic */ cz0[] D = {new cz0("PRESENT", 0), new cz0("ABSENT", 1), new cz0("PRESENT_OPTIONAL", 2), new cz0("ABSENT_OPTIONAL", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    cz0 EF5;

    public static cz0 valueOf(String str) {
        return (cz0) Enum.valueOf(cz0.class, str);
    }

    public static cz0[] values() {
        return (cz0[]) D.clone();
    }
}
