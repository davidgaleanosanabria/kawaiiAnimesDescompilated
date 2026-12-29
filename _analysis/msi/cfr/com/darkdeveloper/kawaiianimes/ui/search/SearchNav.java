/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.search.SearchContent;
import com.darkdeveloper.kawaiianimes.ui.search.SearchMove;
import com.darkdeveloper.kawaiianimes.ui.search.SearchSection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ-\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0002\u0010\u000e\u00ca\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchNav;", "", "<init>", "()V", "isFirstColumn", "", "content", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "index", "", "columns", "next", "move", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMove;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;ILcom/darkdeveloper/kawaiianimes/ui/search/SearchMove;I)Ljava/lang/Integer;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SearchNav {
    public static final SearchNav INSTANCE = new SearchNav();
    @JvmField
    private static int $stable;

    private SearchNav() {
    }

    /*
     * WARNING - void declaration
     */
    public static boolean isFirstColumn(SearchContent content, int index, int columns) {
        void var2_2;
        SearchSection searchSection;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        SearchSection searchSection2 = content.sectionAt(index);
        if (searchSection2 == null) {
            return true;
        }
        SearchSection section = searchSection2;
        return (var1_1 - searchSection.getFrom()) % RangesKt.coerceAtLeast((int)var2_2, (int)1) == false;
    }

    /*
     * WARNING - void declaration
     */
    public static Integer next(SearchContent content, int index, SearchMove move2, int columns) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        Intrinsics.checkNotNullParameter((Object)((Object)move2), (String)"move");
        SearchSection searchSection = content.sectionAt(index);
        if (searchSection == null) {
            return index;
        }
        SearchSection section = searchSection;
        int width = RangesKt.coerceAtLeast((int)columns, (int)1);
        int local = index - section.getFrom();
        int column = local % width;
        int position = content.getSections().indexOf(section);
        switch (WhenMappings.$EnumSwitchMapping$0[var2_2.ordinal()]) {
            case 1: {
                return column == 0 ? index : index - 1;
            }
            case 2: {
                return column == width - 1 || local + 1 >= section.getSize() ? index : index + 1;
            }
            case 3: {
                return 0;
            }
            case 4: {
                return CollectionsKt.getLastIndex(content.getItems());
            }
            case 5: {
                void var1_1;
                if (local >= width) {
                    return index - width;
                }
                if (position == 0) {
                    return null;
                }
                SearchSection previous = content.getSections().get(position - 1);
                int lastRow = (previous.getSize() - 1) / width * width;
                return previous.getFrom() + Math.min((int)(var1_1 + column), previous.getSize() - 1);
            }
            case 6: {
                void var3_3;
                int n;
                void var1_1;
                SearchSection previous;
                if (local + width < section.getSize()) {
                    n = var1_1 + width;
                } else if (local / width < (section.getSize() - 1) / var3_3) {
                    n = section.getUntil() - 1;
                } else if (position < CollectionsKt.getLastIndex(((SearchContent)((Object)previous)).getSections())) {
                    SearchSection searchSection2;
                    SearchSection following = ((SearchContent)((Object)previous)).getSections().get(position + 1);
                    n = following.getFrom() + Math.min(column, searchSection2.getSize() - 1);
                } else {
                    n = var1_1;
                }
                return n;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[SearchMove.values().length];
            try {
                nArray[SearchMove.Left.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SearchMove.Right.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SearchMove.Home.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SearchMove.End.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SearchMove.Up.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SearchMove.Down.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

