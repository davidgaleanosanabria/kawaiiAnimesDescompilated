package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SearchLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchItems.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J8\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\u0006\u0010\u0015\u001a\u00020\u0005J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\fH\u0002J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u000eH\u0002Ê\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItems;", "", "<init>", "()V", "keyOf", "", "animeId", "", "from", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "results", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "history", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "popular", "searching", "", "neighbourAfterRemoval", "items", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "removedKey", "item", "anime", "historyAnime", "searched", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSearchLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchItems\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1745#2:208\n1820#2,3:209\n1745#2:212\n1820#2,3:213\n1745#2:216\n1820#2,3:217\n363#2,7:220\n*S KotlinDebug\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchItems\n*L\n117#1:208\n117#1:209,3\n121#1:212\n121#1:213,3\n125#1:216\n125#1:217,3\n130#1:220,7\n*E\n"})
public final class SearchItems {
    public static final SearchItems INSTANCE = new SearchItems();

    @JvmField
    private static int $stable;

    private SearchItems() {
    }

    private static String keyOf(int animeId) {
        return "anime-" + animeId;
    }

    public final SearchContent from(List<Anime> results, List<SearchedAnime> history, List<Anime> popular, boolean searching) {
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(popular, "popular");
        if (searching) {
            List<Anime> $this$map$iv = results;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Anime p0 = (Anime) item$iv$iv;
                destination$iv$iv.add(item(p0));
            }
            List items = (List) destination$iv$iv;
            return new SearchContent(SearchMode.Results, items, CollectionsKt.listOf(new SearchSection(SectionKind.Results, "Resultados", 0, items.size())));
        }
        if (!history.isEmpty()) {
            List<SearchedAnime> $this$map$iv2 = history;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                SearchedAnime it = (SearchedAnime) item$iv$iv2;
                destination$iv$iv2.add(INSTANCE.item(new Anime(it.getAnimeId(), it.getName(), null, null, it.getPoster(), null, null, AnimeType.UNKNOWN, AnimeStatus.FINISHED, CollectionsKt.emptyList(), null, 0.0d, null, 0, null, null, CollectionsKt.emptyList(), 0L, null, 0, 786432)));
            }
            List items2 = (List) destination$iv$iv2;
            return new SearchContent(SearchMode.Home, items2, CollectionsKt.listOf(new SearchSection(SectionKind.History, "Visto recientemente", 0, items2.size())));
        }
        if (popular.isEmpty()) {
            SearchContent.Companion companion = SearchContent.INSTANCE;
            return SearchContent.Companion.getEmpty();
        }
        List<Anime> $this$map$iv3 = popular;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            Anime p1 = (Anime) item$iv$iv3;
            destination$iv$iv3.add(item(p1));
        }
        List items3 = (List) destination$iv$iv3;
        return new SearchContent(SearchMode.Home, items3, CollectionsKt.listOf(new SearchSection(SectionKind.Popular, "Populares ahora", 0, items3.size())));
    }

    public static String neighbourAfterRemoval(List<SearchItem> items, String removedKey) {
        int i;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(removedKey, "removedKey");
        int index$iv = 0;
        Iterator<SearchItem> it = items.iterator();
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getKey(), removedKey)) {
                    i = index$iv;
                    break;
                }
                index$iv++;
            } else {
                i = -1;
                break;
            }
        }
        int index = i;
        if (i < 0) {
            return null;
        }
        SearchItem searchItem = (SearchItem) CollectionsKt.getOrNull(items, index + 1);
        if (searchItem == null) {
            searchItem = (SearchItem) CollectionsKt.getOrNull(items, index - 1);
        }
        if (searchItem != null) {
            return searchItem.getKey();
        }
        return null;
    }

    private static Anime historyAnime(SearchedAnime searched) {
        return new Anime(searched.getAnimeId(), searched.getName(), null, null, searched.getPoster(), null, null, AnimeType.UNKNOWN, AnimeStatus.FINISHED, CollectionsKt.emptyList(), null, 0.0d, null, 0, null, null, CollectionsKt.emptyList(), 0L, null, 0, 786432);
    }

    private final SearchItem item(Anime anime) {
        return new SearchItem("anime-" + anime.getId(), anime);
    }
}
