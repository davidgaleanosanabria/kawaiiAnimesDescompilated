package com.darkdeveloper.kawaiianimes.ui.downloads;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 com.darkdeveloper.kawaiianimes.ui.downloads.RowAction[], still in use, count: 1, list:
  (r0v5 com.darkdeveloper.kawaiianimes.ui.downloads.RowAction[]) from 0x0059: INVOKE (r0v5 com.darkdeveloper.kawaiianimes.ui.downloads.RowAction[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: DownloadsLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/RowAction.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/RowAction;", "", "<init>", "(Ljava/lang/String;I)V", "Play", "Pause", "Resume", "Retry", "KawaiiAnimesKMP:composeApp"})
public final class RowAction {
    Play,
    Pause,
    Resume,
    Retry;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new RowAction[]{Play, Pause, Resume, Retry});

    public static RowAction[] values() {
        return (RowAction[]) $VALUES.clone();
    }

    public static RowAction valueOf(String value) {
        return (RowAction) Enum.valueOf(RowAction.class, value);
    }

    private static EnumEntries<RowAction> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ RowAction[] $values() {
        return new RowAction[]{Play, Pause, Resume, Retry};
    }

    private RowAction() {
        super($enum$name, $enum$ordinal);
    }

    static {
    }
}
