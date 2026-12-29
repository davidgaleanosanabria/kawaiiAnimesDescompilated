package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wca {
    public static final wca D;
    public static final wca E;
    public static final wca F;
    public static final /* synthetic */ wca[] G;

    static {
        wca wcaVar = new wca("Tabs", 0);
        D = wcaVar;
        wca wcaVar2 = new wca("Indicator", 1);
        E = wcaVar2;
        wca wcaVar3 = new wca("Separator", 2);
        F = wcaVar3;
        G = new wca[]{wcaVar, wcaVar2, wcaVar3};
    }

    public static wca valueOf(String str) {
        return (wca) Enum.valueOf(wca.class, str);
    }

    public static wca[] values() {
        return (wca[]) G.clone();
    }
}
