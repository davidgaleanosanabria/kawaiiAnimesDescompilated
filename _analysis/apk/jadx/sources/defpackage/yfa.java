package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yfa {
    public static final yfa D;
    public static final yfa E;
    public static final yfa F;
    public static final /* synthetic */ yfa[] G;

    static {
        yfa yfaVar = new yfa("Insert", 0);
        D = yfaVar;
        yfa yfaVar2 = new yfa("Delete", 1);
        E = yfaVar2;
        yfa yfaVar3 = new yfa("Replace", 2);
        F = yfaVar3;
        G = new yfa[]{yfaVar, yfaVar2, yfaVar3};
    }

    public static yfa valueOf(String str) {
        return (yfa) Enum.valueOf(yfa.class, str);
    }

    public static yfa[] values() {
        return (yfa[]) G.clone();
    }
}
