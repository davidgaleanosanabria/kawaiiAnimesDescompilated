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
import com.darkdeveloper.kawaiianimes.ui.search.SearchItem;
import com.darkdeveloper.kawaiianimes.ui.search.SearchMode;
import com.darkdeveloper.kawaiianimes.ui.search.SearchSection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000  2\u00020\u0001:\u0001 B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J3\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e\u00ca\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006!"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "", "mode", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMode;", "items", "", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "sections", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchSection;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMode;Ljava/util/List;Ljava/util/List;)V", "getMode", "()Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMode;", "getItems", "()Ljava/util/List;", "getSections", "indexOf", "", "key", "", "sectionAt", "index", "gridIndex", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nSearchLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchContent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n363#2,7:208\n296#2,2:215\n2118#2,4:217\n*S KotlinDebug\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchContent\n*L\n96#1:208,7\n98#1:215,2\n100#1:217,4\n*E\n"})
public final class SearchContent {
    public static final Companion Companion = new Companion(0);
    private final SearchMode mode;
    private final List<SearchItem> items;
    private final List<SearchSection> sections;
    @JvmField
    public static final int $stable;
    private static final SearchContent Empty;

    /*
     * WARNING - void declaration
     */
    public SearchContent(SearchMode mode, List<SearchItem> items2, List<SearchSection> sections) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)mode), (String)"mode");
        Intrinsics.checkNotNullParameter(items2, (String)"items");
        Intrinsics.checkNotNullParameter(sections, (String)"sections");
        this.mode = var1_1;
        this.items = var2_2;
        this.sections = var3_3;
    }

    private /* synthetic */ SearchContent(SearchMode searchMode, List list, List list2, int n) {
        list2 = CollectionsKt.emptyList();
        this(searchMode, list, list2);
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
            Iterator iterator;
            List<SearchItem> $this$indexOfFirst$iv = this.items;
            int index$iv = 0;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object object = iterator.next();
                if (Intrinsics.areEqual((Object)((SearchItem)(object = (SearchItem)object)).getKey(), (Object)key)) {
                    return index$iv;
                }
                ++index$iv;
            }
        }
        return -1;
    }

    /*
     * WARNING - void declaration
     */
    public final SearchSection sectionAt(int index) {
        Object v0;
        block1: {
            Object object = this.sections;
            object = object.iterator();
            while (object.hasNext()) {
                void var3_3;
                Object element$iv = object.next();
                SearchSection it = (SearchSection)element$iv;
                if (!(index >= it.getFrom() && index < it.getUntil())) continue;
                v0 = var3_3;
                break block1;
            }
            v0 = null;
        }
        return v0;
    }

    /*
     * WARNING - void declaration
     */
    public final int gridIndex(int index) {
        int n;
        void $this$count$iv;
        Object object = this.sections;
        int n2 = index;
        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            n = 0;
        } else {
            void var3_4;
            int count$iv = 0;
            object = object.iterator();
            while (object.hasNext()) {
                Object object2 = object.next();
                if (!(((SearchSection)(object2 = (SearchSection)object2)).getFrom() <= index) || ++count$iv >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            n = var3_4;
        }
        int n3 = n;
        return n2 + n3;
    }

    private SearchMode component1() {
        return this.mode;
    }

    private List<SearchItem> component2() {
        return this.items;
    }

    private List<SearchSection> component3() {
        return this.sections;
    }

    /*
     * WARNING - void declaration
     */
    private static SearchContent copy(SearchMode mode, List<SearchItem> items2, List<SearchSection> sections) {
        void var2_2;
        void var1_1;
        SearchMode searchMode;
        Intrinsics.checkNotNullParameter((Object)((Object)mode), (String)"mode");
        Intrinsics.checkNotNullParameter(items2, (String)"items");
        Intrinsics.checkNotNullParameter(sections, (String)"sections");
        return new SearchContent(searchMode, (List<SearchItem>)var1_1, (List<SearchSection>)var2_2);
    }

    private static /* synthetic */ SearchContent copy$default$379b9a59(SearchContent object, SearchMode object2, List list, List list2, int n) {
        if ((n & 1) != 0) {
            object2 = object.mode;
        }
        if ((n & 2) != 0) {
            list = object.items;
        }
        if ((n & 4) != 0) {
            list2 = object.sections;
        }
        SearchMode searchMode = object2;
        List<SearchItem> list3 = list;
        list = list2;
        object2 = list3;
        object = searchMode;
        Intrinsics.checkNotNullParameter((Object)((Object)searchMode), (String)"mode");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"items");
        Intrinsics.checkNotNullParameter(list, (String)"sections");
        return new SearchContent((SearchMode)((Object)object), (List<SearchItem>)object2, list);
    }

    public final String toString() {
        return "SearchContent(mode=" + this.mode + ", items=" + this.items + ", sections=" + this.sections + ")";
    }

    public final int hashCode() {
        int n = this.mode.hashCode();
        n = n * 31 + ((Object)this.items).hashCode();
        n = n * 31 + ((Object)this.sections).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        SearchContent searchContent;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchContent)) {
            return false;
        }
        searchContent = searchContent;
        if (this.mode != searchContent.mode) {
            return false;
        }
        if (!Intrinsics.areEqual(this.items, searchContent.items)) {
            return false;
        }
        return Intrinsics.areEqual(this.sections, searchContent.sections);
    }

    static {
        Empty = new SearchContent(SearchMode.Empty, CollectionsKt.emptyList(), null, 4);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent$Companion;", "", "<init>", "()V", "Empty", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "getEmpty", "()Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public static SearchContent getEmpty() {
            return Empty;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

