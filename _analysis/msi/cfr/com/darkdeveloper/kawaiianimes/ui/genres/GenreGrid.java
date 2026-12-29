/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.genres.GridMove;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J(\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreGrid;", "", "<init>", "()V", "next", "", "index", "move", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GridMove;", "columns", "size", "isFirstColumn", "", "columnsFor", "widthDp", "", "minTileDp", "gapDp", "max", "MIN_COLUMNS", "MAX_COLUMNS", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class GenreGrid {
    public static final GenreGrid INSTANCE = new GenreGrid();
    private static int MIN_COLUMNS = 2;
    private static int MAX_COLUMNS = 6;
    @JvmField
    private static int $stable;

    private GenreGrid() {
    }

    /*
     * WARNING - void declaration
     */
    public static int next(int index, GridMove move2, int columns, int size) {
        void var3_3;
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)((Object)move2), (String)"move");
        if (size <= 0) {
            return 0;
        }
        int safeColumns = RangesKt.coerceAtLeast((int)columns, (int)1);
        int target = switch (WhenMappings.$EnumSwitchMapping$0[move2.ordinal()]) {
            case 1 -> index - 1;
            case 2 -> index + 1;
            case 3 -> index - safeColumns;
            case 4 -> index + safeColumns;
            case 5 -> 0;
            case 6 -> size - 1;
            default -> throw new NoWhenBranchMatchedException();
        };
        if (move2 == GridMove.Left && index % safeColumns == 0) {
            return index;
        }
        if (move2 == GridMove.Right && index % safeColumns == var2_2 - true) {
            return index;
        }
        if (var1_1 == GridMove.Down && target >= size) {
            int n;
            return n;
        }
        return RangesKt.coerceIn((int)target, (int)0, (int)(var3_3 - true));
    }

    /*
     * WARNING - void declaration
     */
    public static boolean isFirstColumn(int index, int columns) {
        void var1_1;
        return index % RangesKt.coerceAtLeast((int)var1_1, (int)1) == 0;
    }

    /*
     * WARNING - void declaration
     */
    public static int columnsFor(float widthDp, float minTileDp, float gapDp, int max) {
        void var3_3;
        void var2_2;
        void var1_1;
        return RangesKt.coerceIn((int)((int)((widthDp + gapDp) / (var1_1 + var2_2))), (int)2, (int)var3_3);
    }

    public static /* synthetic */ int columnsFor$default$528250b7(GenreGrid genreGrid, float f, float f2, float f3, int n, int n2) {
        return GenreGrid.columnsFor(f, 220.0f, 16.0f, 6);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[GridMove.values().length];
            try {
                nArray[GridMove.Left.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[GridMove.Right.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[GridMove.Up.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[GridMove.Down.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[GridMove.Home.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[GridMove.End.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

