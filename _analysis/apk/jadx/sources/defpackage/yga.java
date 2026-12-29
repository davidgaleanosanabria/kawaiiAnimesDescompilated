package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yga {
    public static final yga D;
    public static final yga E;
    public static final /* synthetic */ yga[] F;

    static {
        yga ygaVar = new yga("MergeIfPossible", 0);
        D = ygaVar;
        yga ygaVar2 = new yga("ClearHistory", 1);
        yga ygaVar3 = new yga("NeverMerge", 2);
        E = ygaVar3;
        F = new yga[]{ygaVar, ygaVar2, ygaVar3};
    }

    public static yga valueOf(String str) {
        return (yga) Enum.valueOf(yga.class, str);
    }

    public static yga[] values() {
        return (yga[]) F.clone();
    }
}
