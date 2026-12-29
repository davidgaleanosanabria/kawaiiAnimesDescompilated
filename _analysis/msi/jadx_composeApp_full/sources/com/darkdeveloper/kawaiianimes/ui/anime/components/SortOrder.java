package com.darkdeveloper.kawaiianimes.ui.anime.components;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.darkdeveloper.kawaiianimes.ui.anime.components.SortOrder[], still in use, count: 1, list:
  (r0v3 com.darkdeveloper.kawaiianimes.ui.anime.components.SortOrder[]) from 0x0037: INVOKE (r0v3 com.darkdeveloper.kawaiianimes.ui.anime.components.SortOrder[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: EpisodeGrid.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/SortOrder.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/components/SortOrder;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "NEWEST", "OLDEST", "KawaiiAnimesKMP:composeApp"})
final class SortOrder {
    NEWEST("Más nuevos"),
    OLDEST("Más antiguos");

    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new SortOrder[]{NEWEST, OLDEST});

    public static SortOrder[] values() {
        return (SortOrder[]) $VALUES.clone();
    }

    public static SortOrder valueOf(String value) {
        return (SortOrder) Enum.valueOf(SortOrder.class, value);
    }

    public static EnumEntries<SortOrder> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SortOrder[] $values() {
        return new SortOrder[]{NEWEST, OLDEST};
    }

    private SortOrder(String label) {
        super($enum$name, $enum$ordinal);
        this.label = label;
    }

    public final String getLabel() {
        return this.label;
    }

    static {
    }
}
