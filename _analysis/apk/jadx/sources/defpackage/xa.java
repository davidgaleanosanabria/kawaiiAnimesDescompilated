package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xa {
    public static final xa D;
    public static final xa E;
    public static final xa F;
    public static final /* synthetic */ xa[] G;

    static {
        xa xaVar = new xa("MOBILE", 0);
        D = xaVar;
        xa xaVar2 = new xa("TELEVISION", 1);
        E = xaVar2;
        xa xaVar3 = new xa("DESKTOP", 2);
        F = xaVar3;
        G = new xa[]{xaVar, xaVar2, xaVar3};
    }

    public static xa valueOf(String str) {
        return (xa) Enum.valueOf(xa.class, str);
    }

    public static xa[] values() {
        return (xa[]) G.clone();
    }
}
