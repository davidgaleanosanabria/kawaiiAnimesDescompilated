package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class s90 {
    public static final s90 D;
    public static final s90 E;
    public static final /* synthetic */ s90[] F;

    static {
        s90 s90Var = new s90("CALL_BY_NAME", 0);
        D = s90Var;
        s90 s90Var2 = new s90("POSITIONAL_CALL", 1);
        E = s90Var2;
        F = new s90[]{s90Var, s90Var2};
    }

    public static s90 valueOf(String str) {
        return (s90) Enum.valueOf(s90.class, str);
    }

    public static s90[] values() {
        return (s90[]) F.clone();
    }
}
