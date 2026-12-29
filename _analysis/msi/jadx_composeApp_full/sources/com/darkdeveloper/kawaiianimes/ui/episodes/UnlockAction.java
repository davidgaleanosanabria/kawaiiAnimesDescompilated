package com.darkdeveloper.kawaiianimes.ui.episodes;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.darkdeveloper.kawaiianimes.ui.episodes.UnlockAction[], still in use, count: 1, list:
  (r0v4 com.darkdeveloper.kawaiianimes.ui.episodes.UnlockAction[]) from 0x0046: INVOKE (r0v4 com.darkdeveloper.kawaiianimes.ui.episodes.UnlockAction[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: UnlockLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/UnlockAction.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockAction;", "", "<init>", "(Ljava/lang/String;I)V", "SpendPoint", "OpenPoints", "Dismiss", "KawaiiAnimesKMP:composeApp"})
public final class UnlockAction {
    SpendPoint,
    OpenPoints,
    Dismiss;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new UnlockAction[]{SpendPoint, OpenPoints, Dismiss});

    public static UnlockAction[] values() {
        return (UnlockAction[]) $VALUES.clone();
    }

    public static UnlockAction valueOf(String value) {
        return (UnlockAction) Enum.valueOf(UnlockAction.class, value);
    }

    private static EnumEntries<UnlockAction> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ UnlockAction[] $values() {
        return new UnlockAction[]{SpendPoint, OpenPoints, Dismiss};
    }

    private UnlockAction() {
        super($enum$name, $enum$ordinal);
    }

    static {
    }
}
