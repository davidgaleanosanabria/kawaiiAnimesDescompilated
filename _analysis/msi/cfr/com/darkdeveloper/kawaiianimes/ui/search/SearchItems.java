/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import com.darkdeveloper.kawaiianimes.ui.search.SearchContent;
import com.darkdeveloper.kawaiianimes.ui.search.SearchItem;
import com.darkdeveloper.kawaiianimes.ui.search.SearchMode;
import com.darkdeveloper.kawaiianimes.ui.search.SearchSection;
import com.darkdeveloper.kawaiianimes.ui.search.SectionKind;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J8\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\u0006\u0010\u0015\u001a\u00020\u0005J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\fH\u0002J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u000eH\u0002\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItems;", "", "<init>", "()V", "keyOf", "", "animeId", "", "from", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "results", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "history", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "popular", "searching", "", "neighbourAfterRemoval", "items", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "removedKey", "item", "anime", "historyAnime", "searched", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nSearchLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchItems\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1745#2:208\n1820#2,3:209\n1745#2:212\n1820#2,3:213\n1745#2:216\n1820#2,3:217\n363#2,7:220\n*S KotlinDebug\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchItems\n*L\n117#1:208\n117#1:209,3\n121#1:212\n121#1:213,3\n125#1:216\n125#1:217,3\n130#1:220,7\n*E\n"})
public final class SearchItems {
    public static final SearchItems INSTANCE = new SearchItems();
    @JvmField
    private static int $stable;

    private SearchItems() {
    }

    private static String keyOf(int animeId) {
        return "anime-" + animeId;
    }

    /*
     * WARNING - void declaration
     */
    public final SearchContent from(List<Anime> results, List<SearchedAnime> history, List<Anime> popular, boolean searching) {
        void var1_1;
        Iterator iterator;
        String it;
        List items2;
        Object item$iv$iv;
        Iterator $this$mapTo$iv$iv;
        Collection destination$iv$iv;
        Iterable $this$map$iv;
        Intrinsics.checkNotNullParameter(results, (String)"results");
        Intrinsics.checkNotNullParameter(history, (String)"history");
        Intrinsics.checkNotNullParameter(popular, (String)"popular");
        if (searching) {
            $this$map$iv = results;
            history = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
            while ($this$mapTo$iv$iv.hasNext()) {
                void p0;
                item$iv$iv = $this$mapTo$iv$iv.next();
                item$iv$iv = (Anime)item$iv$iv;
                Collection collection = destination$iv$iv;
                collection.add(this.item((Anime)p0));
            }
            items2 = (List)destination$iv$iv;
            return new SearchContent(SearchMode.Results, items2, CollectionsKt.listOf((Object)new SearchSection(SectionKind.Results, "Resultados", 0, items2.size())));
        }
        if (!((Collection)((Object)$this$mapTo$iv$iv)).isEmpty()) {
            $this$map$iv = (Iterable)((Object)$this$mapTo$iv$iv);
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
            while ($this$mapTo$iv$iv.hasNext()) {
                item$iv$iv = $this$mapTo$iv$iv.next();
                item$iv$iv = (SearchedAnime)item$iv$iv;
                Collection collection = destination$iv$iv;
                int n = ((SearchedAnime)((Object)it)).getAnimeId();
                String string2 = ((SearchedAnime)((Object)it)).getName();
                it = ((SearchedAnime)((Object)it)).getPoster();
                AnimeType animeType = AnimeType.UNKNOWN;
                AnimeStatus animeStatus = AnimeStatus.FINISHED;
                List list = CollectionsKt.emptyList();
                List list2 = CollectionsKt.emptyList();
                collection.add(INSTANCE.item(new Anime(n, string2, null, null, it, null, null, animeType, animeStatus, list, null, 0.0, null, 0, null, null, list2, 0L, null, 0, 786432)));
            }
            items2 = (List)destination$iv$iv;
            return new SearchContent(SearchMode.Home, items2, CollectionsKt.listOf((Object)new SearchSection(SectionKind.History, "Visto recientemente", 0, items2.size())));
        }
        if (it.isEmpty()) {
            return SearchContent.Companion.getEmpty();
        }
        $this$map$iv = (Iterable)((Object)it);
        $this$mapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var3_3;
            item$iv$iv = iterator.next();
            item$iv$iv = (Anime)item$iv$iv;
            Collection collection = destination$iv$iv;
            collection.add(this.item((Anime)var3_3));
        }
        items2 = (List)destination$iv$iv;
        return new SearchContent(SearchMode.Home, items2, CollectionsKt.listOf((Object)new SearchSection(SectionKind.Popular, "Populares ahora", 0, var1_1.size())));
    }

    /*
     * WARNING - void declaration
     */
    public static String neighbourAfterRemoval(List<SearchItem> items2, String removedKey) {
        int index;
        int n;
        block5: {
            Iterator iterator;
            Intrinsics.checkNotNullParameter(items2, (String)"items");
            Intrinsics.checkNotNullParameter((Object)removedKey, (String)"removedKey");
            List<SearchItem> $this$indexOfFirst$iv = items2;
            int index$iv = 0;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object object = iterator.next();
                if (Intrinsics.areEqual((Object)((SearchItem)(object = (SearchItem)object)).getKey(), (Object)removedKey)) {
                    n = index$iv;
                    break block5;
                }
                ++index$iv;
            }
            n = index = -1;
        }
        if (n < 0) {
            return null;
        }
        SearchItem searchItem = (SearchItem)CollectionsKt.getOrNull(items2, (int)(index + 1));
        if (searchItem == null) {
            void var1_2;
            List<SearchItem> list;
            searchItem = (SearchItem)CollectionsKt.getOrNull(list, (int)(var1_2 - true));
        }
        if (searchItem != null) {
            return searchItem.getKey();
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private final SearchItem item(Anime anime) {
        void var1_1;
        int n = anime.getId();
        return new SearchItem("anime-" + n, (Anime)var1_1);
    }

    private static Anime historyAnime(SearchedAnime searched) {
        String string2;
        int n = searched.getAnimeId();
        String string3 = searched.getName();
        string2 = ((SearchedAnime)((Object)string2)).getPoster();
        AnimeType animeType = AnimeType.UNKNOWN;
        AnimeStatus animeStatus = AnimeStatus.FINISHED;
        List list = CollectionsKt.emptyList();
        List list2 = CollectionsKt.emptyList();
        return new Anime(n, string3, null, null, string2, null, null, animeType, animeStatus, list, null, 0.0, null, 0, null, null, list2, 0L, null, 0, 786432);
    }
}

