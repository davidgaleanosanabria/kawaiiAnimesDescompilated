package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SearchLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchNav.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ-\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000eÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchNav;", "", "<init>", "()V", "isFirstColumn", "", "content", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "index", "", "columns", "next", "move", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMove;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;ILcom/darkdeveloper/kawaiianimes/ui/search/SearchMove;I)Ljava/lang/Integer;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class SearchNav {
    public static final SearchNav INSTANCE = new SearchNav();

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: SearchLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchNav$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SearchMove.values().length];
            try {
                iArr[SearchMove.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SearchMove.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SearchMove.Home.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SearchMove.End.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SearchMove.Up.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SearchMove.Down.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SearchNav() {
    }

    public static boolean isFirstColumn(SearchContent content, int index, int columns) {
        Intrinsics.checkNotNullParameter(content, "content");
        SearchSection section = content.sectionAt(index);
        return section == null || (index - section.getFrom()) % RangesKt.coerceAtLeast(columns, 1) == 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static Integer next(SearchContent content, int index, SearchMove move, int columns) throws NoWhenBranchMatchedException {
        int from;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(move, "move");
        SearchSection section = content.sectionAt(index);
        if (section == null) {
            return Integer.valueOf(index);
        }
        int width = RangesKt.coerceAtLeast(columns, 1);
        int local = index - section.getFrom();
        int column = local % width;
        int position = content.getSections().indexOf(section);
        switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
            case 1:
                return Integer.valueOf(column == 0 ? index : index - 1);
            case 2:
                return Integer.valueOf((column == width - 1 || local + 1 >= section.getSize()) ? index : index + 1);
            case 3:
                return 0;
            case 4:
                return Integer.valueOf(CollectionsKt.getLastIndex(content.getItems()));
            case 5:
                if (local >= width) {
                    return Integer.valueOf(index - width);
                }
                if (position == 0) {
                    return null;
                }
                SearchSection previous = content.getSections().get(position - 1);
                int lastRow = ((previous.getSize() - 1) / width) * width;
                return Integer.valueOf(previous.getFrom() + Math.min(lastRow + column, previous.getSize() - 1));
            case 6:
                if (local + width < section.getSize()) {
                    from = index + width;
                } else if (local / width < (section.getSize() - 1) / width) {
                    from = section.getUntil() - 1;
                } else if (position < CollectionsKt.getLastIndex(content.getSections())) {
                    SearchSection following = content.getSections().get(position + 1);
                    from = following.getFrom() + Math.min(column, following.getSize() - 1);
                } else {
                    from = index;
                }
                return Integer.valueOf(from);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
