package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class s41 {
    public static final s41 D;
    public static final /* synthetic */ s41[] E;

    static {
        s41 s41Var = new s41("UNKNOWN", 0);
        D = s41Var;
        E = new s41[]{s41Var, new s41("STRING", 1)};
    }

    public static s41 valueOf(String str) {
        return (s41) Enum.valueOf(s41.class, str);
    }

    public static s41[] values() {
        return (s41[]) E.clone();
    }
}
