package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uwa {
    public static final uwa D;
    public static final uwa E;
    public static final uwa F;
    public static final /* synthetic */ uwa[] G;

    static {
        uwa uwaVar = new uwa("ContinueTraversal", 0);
        D = uwaVar;
        uwa uwaVar2 = new uwa("SkipSubtreeAndContinueTraversal", 1);
        E = uwaVar2;
        uwa uwaVar3 = new uwa("CancelTraversal", 2);
        F = uwaVar3;
        G = new uwa[]{uwaVar, uwaVar2, uwaVar3};
    }

    public static uwa valueOf(String str) {
        return (uwa) Enum.valueOf(uwa.class, str);
    }

    public static uwa[] values() {
        return (uwa[]) G.clone();
    }
}
