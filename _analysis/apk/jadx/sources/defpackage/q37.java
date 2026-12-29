package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q37 {
    public static final q37 D;
    public static final /* synthetic */ q37[] E;

    static {
        q37 q37Var = new q37("Default", 0);
        D = q37Var;
        E = new q37[]{q37Var, new q37("UserInput", 1), new q37("PreventUserInput", 2)};
    }

    public static q37 valueOf(String str) {
        return (q37) Enum.valueOf(q37.class, str);
    }

    public static q37[] values() {
        return (q37[]) E.clone();
    }
}
