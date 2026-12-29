package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y0a {
    public static final y0a D;
    public static final y0a E;
    public static final y0a F;
    public static final /* synthetic */ y0a[] G;

    static {
        y0a y0aVar = new y0a("NoRequest", 0);
        D = y0aVar;
        y0a y0aVar2 = new y0a("MatchFound", 1);
        E = y0aVar2;
        y0a y0aVar3 = new y0a("VisibleContentAbsentDuringTransition", 2);
        F = y0aVar3;
        G = new y0a[]{y0aVar, y0aVar2, y0aVar3, new y0a("NoMatchFound", 3)};
    }

    public static y0a valueOf(String str) {
        return (y0a) Enum.valueOf(y0a.class, str);
    }

    public static y0a[] values() {
        return (y0a[]) G.clone();
    }
}
