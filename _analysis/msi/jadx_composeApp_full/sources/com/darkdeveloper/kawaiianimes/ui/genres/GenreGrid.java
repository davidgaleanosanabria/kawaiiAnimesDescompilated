package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: GenreLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreGrid.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J(\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreGrid;", "", "<init>", "()V", "next", "", "index", "move", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GridMove;", "columns", "size", "isFirstColumn", "", "columnsFor", "widthDp", "", "minTileDp", "gapDp", "max", "MIN_COLUMNS", "MAX_COLUMNS", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class GenreGrid {
    public static final GenreGrid INSTANCE = new GenreGrid();
    private static int MIN_COLUMNS = 2;
    private static int MAX_COLUMNS = 6;

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: GenreLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreGrid$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GridMove.values().length];
            try {
                iArr[GridMove.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GridMove.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GridMove.Up.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GridMove.Down.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GridMove.Home.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GridMove.End.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private GenreGrid() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static int next(int index, GridMove move, int columns, int size) throws NoWhenBranchMatchedException {
        int i;
        Intrinsics.checkNotNullParameter(move, "move");
        if (size <= 0) {
            return 0;
        }
        int safeColumns = RangesKt.coerceAtLeast(columns, 1);
        switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
            case 1:
                i = index - 1;
                break;
            case 2:
                i = index + 1;
                break;
            case 3:
                i = index - safeColumns;
                break;
            case 4:
                i = index + safeColumns;
                break;
            case 5:
                i = 0;
                break;
            case 6:
                i = size - 1;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int target = i;
        if (move == GridMove.Left && index % safeColumns == 0) {
            return index;
        }
        if (move == GridMove.Right && index % safeColumns == safeColumns - 1) {
            return index;
        }
        return (move != GridMove.Down || target < size) ? RangesKt.coerceIn(target, 0, size - 1) : index;
    }

    public static boolean isFirstColumn(int index, int columns) {
        return index % RangesKt.coerceAtLeast(columns, 1) == 0;
    }

    public static int columnsFor(float widthDp, float minTileDp, float gapDp, int max) {
        return RangesKt.coerceIn((int) ((widthDp + gapDp) / (minTileDp + gapDp)), 2, max);
    }
}
