package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cl9 {
    public static final /* synthetic */ cl9[] D = {new cl9("CornerExtraLarge", 0), new cl9("CornerExtraLargeTop", 1), new cl9("CornerExtraSmall", 2), new cl9("CornerExtraSmallTop", 3), new cl9("CornerFull", 4), new cl9("CornerLarge", 5), new cl9("CornerLargeEnd", 6), new cl9("CornerLargeTop", 7), new cl9("CornerMedium", 8), new cl9("CornerNone", 9), new cl9("CornerSmall", 10)};

    /* JADX INFO: Fake field, exist only in values array */
    cl9 EF5;

    public static cl9 valueOf(String str) {
        return (cl9) Enum.valueOf(cl9.class, str);
    }

    public static cl9[] values() {
        return (cl9[]) D.clone();
    }
}
