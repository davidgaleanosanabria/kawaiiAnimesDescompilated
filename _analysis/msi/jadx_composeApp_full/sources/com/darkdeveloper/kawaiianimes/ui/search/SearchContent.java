package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SearchLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchContent.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000  2\u00020\u0001:\u0001 B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eÊ\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002¨\u0006!"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "", "mode", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMode;", "items", "", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "sections", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchSection;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMode;Ljava/util/List;Ljava/util/List;)V", "getMode", "()Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMode;", "getItems", "()Ljava/util/List;", "getSections", "indexOf", "", "key", "", "sectionAt", "index", "gridIndex", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSearchLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchContent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n363#2,7:208\n296#2,2:215\n2118#2,4:217\n*S KotlinDebug\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchContent\n*L\n96#1:208,7\n98#1:215,2\n100#1:217,4\n*E\n"})
public final /* data */ class SearchContent {
    private final SearchMode mode;
    private final List<SearchItem> items;
    private final List<SearchSection> sections;

    @JvmField
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final SearchContent Empty = new SearchContent(SearchMode.Empty, CollectionsKt.emptyList(), null, 4);

    private SearchMode component1() {
        return this.mode;
    }

    private List<SearchItem> component2() {
        return this.items;
    }

    private List<SearchSection> component3() {
        return this.sections;
    }

    private static SearchContent copy(SearchMode mode, List<SearchItem> items, List<SearchSection> sections) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new SearchContent(mode, items, sections);
    }

    public final String toString() {
        return "SearchContent(mode=" + this.mode + ", items=" + this.items + ", sections=" + this.sections + ")";
    }

    public final int hashCode() {
        return (((this.mode.hashCode() * 31) + this.items.hashCode()) * 31) + this.sections.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchContent)) {
            return false;
        }
        SearchContent searchContent = (SearchContent) other;
        return this.mode == searchContent.mode && Intrinsics.areEqual(this.items, searchContent.items) && Intrinsics.areEqual(this.sections, searchContent.sections);
    }

    public SearchContent(SearchMode mode, List<SearchItem> list, List<SearchSection> list2) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(list2, "sections");
        this.mode = mode;
        this.items = list;
        this.sections = list2;
    }

    private /* synthetic */ SearchContent(SearchMode searchMode, List list, List list2, int i) {
        this(searchMode, list, CollectionsKt.emptyList());
    }

    private SearchMode getMode() {
        return this.mode;
    }

    public final List<SearchItem> getItems() {
        return this.items;
    }

    public final List<SearchSection> getSections() {
        return this.sections;
    }

    public final int indexOf(String key) {
        if (key != null) {
            int index$iv = 0;
            Iterator<SearchItem> it = this.items.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getKey(), key)) {
                    return index$iv;
                }
                index$iv++;
            }
            return -1;
        }
        return -1;
    }

    public final SearchSection sectionAt(int index) {
        Object obj;
        for (Object element$iv : this.sections) {
            SearchSection it = (SearchSection) element$iv;
            if (index >= it.getFrom() && index < it.getUntil()) {
                obj = element$iv;
                return (SearchSection) obj;
            }
        }
        obj = null;
        return (SearchSection) obj;
    }

    public final int gridIndex(int index) {
        int i;
        Iterable $this$count$iv = this.sections;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            i = 0;
        } else {
            int count$iv = 0;
            Iterator it = $this$count$iv.iterator();
            while (it.hasNext()) {
                if (((SearchSection) it.next()).getFrom() <= index) {
                    count$iv++;
                    if (count$iv < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i = count$iv;
        }
        return index + i;
    }

    /* JADX INFO: compiled from: SearchLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchContent$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent$Companion;", "", "<init>", "()V", "Empty", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "getEmpty", "()Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static SearchContent getEmpty() {
            return SearchContent.Empty;
        }
    }

    private static /* synthetic */ SearchContent copy$default$379b9a59(SearchContent searchContent, SearchMode searchMode, List list, List list2, int i) {
        if ((i & 1) != 0) {
            searchMode = searchContent.mode;
        }
        if ((i & 2) != 0) {
            list = searchContent.items;
        }
        if ((i & 4) != 0) {
            list2 = searchContent.sections;
        }
        SearchMode searchMode2 = searchMode;
        List list3 = list;
        List list4 = list2;
        Intrinsics.checkNotNullParameter(searchMode2, "mode");
        Intrinsics.checkNotNullParameter(list3, "items");
        Intrinsics.checkNotNullParameter(list4, "sections");
        return new SearchContent(searchMode2, list3, list4);
    }
}
