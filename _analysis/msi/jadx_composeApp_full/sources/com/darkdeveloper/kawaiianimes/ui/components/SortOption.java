package com.darkdeveloper.kawaiianimes.ui.components;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v11 com.darkdeveloper.kawaiianimes.ui.components.SortOption[], still in use, count: 1, list:
  (r0v11 com.darkdeveloper.kawaiianimes.ui.components.SortOption[]) from 0x00d4: INVOKE (r0v11 com.darkdeveloper.kawaiianimes.ui.components.SortOption[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: FilterableGridHeader.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/SortOption.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;", "", "<init>", "(Ljava/lang/String;I)V", "NAME_ASC", "NAME_DESC", "RECENT_FIRST", "OLDEST_FIRST", "RATING_DESC", "RATING_ASC", "VIEWS_DESC", "VIEWS_ASC", "EPISODES_DESC", "EPISODES_ASC", "KawaiiAnimesKMP:composeApp"})
public final class SortOption {
    NAME_ASC,
    NAME_DESC,
    RECENT_FIRST,
    OLDEST_FIRST,
    RATING_DESC,
    RATING_ASC,
    VIEWS_DESC,
    VIEWS_ASC,
    EPISODES_DESC,
    EPISODES_ASC;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new SortOption[]{NAME_ASC, NAME_DESC, RECENT_FIRST, OLDEST_FIRST, RATING_DESC, RATING_ASC, VIEWS_DESC, VIEWS_ASC, EPISODES_DESC, EPISODES_ASC});

    public static SortOption[] values() {
        return (SortOption[]) $VALUES.clone();
    }

    public static SortOption valueOf(String value) {
        return (SortOption) Enum.valueOf(SortOption.class, value);
    }

    public static EnumEntries<SortOption> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SortOption[] $values() {
        return new SortOption[]{NAME_ASC, NAME_DESC, RECENT_FIRST, OLDEST_FIRST, RATING_DESC, RATING_ASC, VIEWS_DESC, VIEWS_ASC, EPISODES_DESC, EPISODES_ASC};
    }

    private SortOption() {
        super($enum$name, $enum$ordinal);
    }

    static {
    }
}
