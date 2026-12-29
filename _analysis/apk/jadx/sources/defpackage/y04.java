package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class y04 {
    public static final y04 D;
    public static final /* synthetic */ y04[] E;

    static {
        y04 y04Var = new y04("TOP_DOWN", 0);
        D = y04Var;
        E = new y04[]{y04Var, new y04("BOTTOM_UP", 1)};
    }

    public static y04 valueOf(String str) {
        return (y04) Enum.valueOf(y04.class, str);
    }

    public static y04[] values() {
        return (y04[]) E.clone();
    }
}
