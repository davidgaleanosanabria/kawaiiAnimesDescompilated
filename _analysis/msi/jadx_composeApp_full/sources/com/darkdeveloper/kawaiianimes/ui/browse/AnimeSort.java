package com.darkdeveloper.kawaiianimes.ui.browse;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v13 com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort[], still in use, count: 1, list:
  (r0v13 com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort[]) from 0x0116: INVOKE (r0v13 com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
/* JADX INFO: compiled from: AnimeListLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/AnimeSort.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "NameAsc", "NameDesc", "Recent", "Oldest", "Views", "FewestViews", "Rating", "LowestRating", "Episodes", "FewestEpisodes", "Added", "ListAdded", "KawaiiAnimesKMP:composeApp"})
public final class AnimeSort {
    NameAsc("A–Z"),
    NameDesc("Z–A"),
    Recent("Más recientes"),
    Oldest("Más antiguos"),
    Views("Más vistos"),
    FewestViews("Menos vistos"),
    Rating("Mejor valorados"),
    LowestRating("Peor valorados"),
    Episodes("Más episodios"),
    FewestEpisodes("Menos episodios"),
    Added("Añadidos recientemente"),
    ListAdded("Añadidos a la lista");

    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new AnimeSort[]{NameAsc, NameDesc, Recent, Oldest, Views, FewestViews, Rating, LowestRating, Episodes, FewestEpisodes, Added, ListAdded});

    public static AnimeSort[] values() {
        return (AnimeSort[]) $VALUES.clone();
    }

    public static AnimeSort valueOf(String value) {
        return (AnimeSort) Enum.valueOf(AnimeSort.class, value);
    }

    public static EnumEntries<AnimeSort> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AnimeSort[] $values() {
        return new AnimeSort[]{NameAsc, NameDesc, Recent, Oldest, Views, FewestViews, Rating, LowestRating, Episodes, FewestEpisodes, Added, ListAdded};
    }

    private AnimeSort(String label) {
        super($enum$name, $enum$ordinal);
        this.label = label;
    }

    public final String getLabel() {
        return this.label;
    }

    static {
    }
}
