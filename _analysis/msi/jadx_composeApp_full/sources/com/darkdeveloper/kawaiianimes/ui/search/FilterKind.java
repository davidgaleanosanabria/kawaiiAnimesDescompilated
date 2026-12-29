package com.darkdeveloper.kawaiianimes.ui.search;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 com.darkdeveloper.kawaiianimes.ui.search.FilterKind[], still in use, count: 1, list:
  (r0v6 com.darkdeveloper.kawaiianimes.ui.search.FilterKind[]) from 0x007b: INVOKE (r0v6 com.darkdeveloper.kawaiianimes.ui.search.FilterKind[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: SearchLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/FilterKind.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "", "label", "", "multi", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getMulti", "()Z", "Type", "Status", "Year", "Language", "Genre", "KawaiiAnimesKMP:composeApp"})
public final class FilterKind {
    Type("Tipo", false),
    Status("Estado", false),
    Year("Año", false),
    Language("Idioma", true),
    Genre("Géneros", true);

    private final String label;
    private final boolean multi;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new FilterKind[]{Type, Status, Year, Language, Genre});

    public static FilterKind[] values() {
        return (FilterKind[]) $VALUES.clone();
    }

    public static FilterKind valueOf(String value) {
        return (FilterKind) Enum.valueOf(FilterKind.class, value);
    }

    public static EnumEntries<FilterKind> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ FilterKind[] $values() {
        return new FilterKind[]{Type, Status, Year, Language, Genre};
    }

    private FilterKind(String label, boolean multi) {
        super($enum$name, $enum$ordinal);
        this.label = label;
        this.multi = multi;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getMulti() {
        return this.multi;
    }

    static {
    }
}
