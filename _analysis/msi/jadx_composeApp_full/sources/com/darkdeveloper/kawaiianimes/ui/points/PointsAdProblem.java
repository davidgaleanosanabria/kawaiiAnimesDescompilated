package com.darkdeveloper.kawaiianimes.ui.points;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.darkdeveloper.kawaiianimes.ui.points.PointsAdProblem[], still in use, count: 1, list:
  (r0v4 com.darkdeveloper.kawaiianimes.ui.points.PointsAdProblem[]) from 0x0046: INVOKE (r0v4 com.darkdeveloper.kawaiianimes.ui.points.PointsAdProblem[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: PointsViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;", "", "<init>", "(Ljava/lang/String;I)V", "NO_INTERNET", "CONNECTION_BLOCKED", "LOAD_FAILED", "KawaiiAnimesKMP:composeApp"})
public final class PointsAdProblem {
    NO_INTERNET,
    CONNECTION_BLOCKED,
    LOAD_FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new PointsAdProblem[]{NO_INTERNET, CONNECTION_BLOCKED, LOAD_FAILED});

    public static PointsAdProblem[] values() {
        return (PointsAdProblem[]) $VALUES.clone();
    }

    public static PointsAdProblem valueOf(String value) {
        return (PointsAdProblem) Enum.valueOf(PointsAdProblem.class, value);
    }

    private static EnumEntries<PointsAdProblem> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ PointsAdProblem[] $values() {
        return new PointsAdProblem[]{NO_INTERNET, CONNECTION_BLOCKED, LOAD_FAILED};
    }

    private PointsAdProblem() {
        super($enum$name, $enum$ordinal);
    }

    static {
    }
}
