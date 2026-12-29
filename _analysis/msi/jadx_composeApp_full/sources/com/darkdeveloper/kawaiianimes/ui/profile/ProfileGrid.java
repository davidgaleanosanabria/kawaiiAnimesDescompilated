package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ProfileLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileGrid.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J$\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileGrid;", "", "<init>", "()V", "rowSizes", "", "", "actionCount", "shelves", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;", "clamp", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "cursor", "sizes", "move", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileMove;", "shelfIndex", "row", "headerRow", "postersRow", "isHeaderRow", "", "itemIndex", "ROWS_PER_SHELF", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nProfileLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileGrid\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1550#2:127\n1639#2,5:128\n*S KotlinDebug\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileGrid\n*L\n76#1:127\n76#1:128,5\n*E\n"})
public final class ProfileGrid {
    public static final ProfileGrid INSTANCE = new ProfileGrid();
    private static final int ROWS_PER_SHELF = 2;

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: ProfileLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileGrid$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileMove.values().length];
            try {
                iArr[ProfileMove.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileMove.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileMove.Up.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProfileMove.Down.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ProfileGrid() {
    }

    public static List<Integer> rowSizes(int actionCount, List<ProfileShelf> shelves) {
        Intrinsics.checkNotNullParameter(shelves, "shelves");
        List listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(actionCount), Integer.valueOf(ProfileListType.getEntries().size())});
        List<ProfileShelf> $this$flatMap$iv = shelves;
        Collection destination$iv$iv = new ArrayList();
        for (ProfileShelf it : $this$flatMap$iv) {
            Iterable list$iv$iv = CollectionsKt.listOf(new Integer[]{1, Integer.valueOf(it.getShown().size())});
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return CollectionsKt.plus(listListOf, (List) destination$iv$iv);
    }

    public static ProfileCursor clamp(ProfileCursor cursor, List<Integer> sizes) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        int row = RangesKt.coerceIn(cursor.getRow(), 0, CollectionsKt.getLastIndex(sizes));
        return new ProfileCursor(row, RangesKt.coerceIn(cursor.getCol(), 0, RangesKt.coerceAtLeast(sizes.get(row).intValue() - 1, 0)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ProfileCursor move(ProfileCursor cursor, ProfileMove move, List<Integer> sizes) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(move, "move");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        ProfileCursor safe = clamp(cursor, sizes);
        switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
            case 1:
                return ProfileCursor.copy$default$1cc07dc(safe, 0, RangesKt.coerceAtLeast(safe.getCol() - 1, 0), 1);
            case 2:
                return ProfileCursor.copy$default$1cc07dc(safe, 0, RangesKt.coerceAtMost(safe.getCol() + 1, sizes.get(safe.getRow()).intValue() - 1), 1);
            case 3:
                return safe.getRow() == 0 ? safe : clamp(new ProfileCursor(safe.getRow() - 1, safe.getCol()), sizes);
            case 4:
                return safe.getRow() >= CollectionsKt.getLastIndex(sizes) ? safe : clamp(new ProfileCursor(safe.getRow() + 1, safe.getCol()), sizes);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static int shelfIndex(int row) {
        return (row - 2) / 2;
    }

    public static int headerRow(int shelfIndex) {
        return 2 + (shelfIndex << 1);
    }

    public static boolean isHeaderRow(int row) {
        return row >= 2 && (row - 2) % 2 == 0;
    }

    public final int postersRow(int shelfIndex) {
        return 2 + (shelfIndex << 1) + 1;
    }

    public final int itemIndex(int row) {
        return row < 2 ? row : 2 + ((row - 2) / 2);
    }
}
