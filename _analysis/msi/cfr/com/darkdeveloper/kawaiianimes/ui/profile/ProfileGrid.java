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
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileCursor;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileMove;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileShelf;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J$\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileGrid;", "", "<init>", "()V", "rowSizes", "", "", "actionCount", "shelves", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;", "clamp", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "cursor", "sizes", "move", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileMove;", "shelfIndex", "row", "headerRow", "postersRow", "isHeaderRow", "", "itemIndex", "ROWS_PER_SHELF", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nProfileLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileGrid\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1550#2:127\n1639#2,5:128\n*S KotlinDebug\n*F\n+ 1 ProfileLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileGrid\n*L\n76#1:127\n76#1:128,5\n*E\n"})
public final class ProfileGrid {
    public static final ProfileGrid INSTANCE = new ProfileGrid();
    private static final int ROWS_PER_SHELF = 2;
    @JvmField
    private static int $stable;

    private ProfileGrid() {
    }

    /*
     * WARNING - void declaration
     */
    public static List<Integer> rowSizes(int actionCount2, List<ProfileShelf> shelves) {
        void var1_2;
        Iterator iterator;
        Object $this$flatMap$iv;
        Intrinsics.checkNotNullParameter(shelves, (String)"shelves");
        Object[] objectArray = new Integer[2];
        Object object = objectArray;
        objectArray[0] = actionCount2;
        object[1] = ProfileListType.getEntries().size();
        Collection collection = CollectionsKt.listOf((Object[])object);
        object = shelves;
        Collection collection2 = collection;
        void actionCount2 = $this$flatMap$iv;
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            $this$flatMap$iv = iterator.next();
            ProfileShelf it = (ProfileShelf)$this$flatMap$iv;
            Object[] objectArray2 = new Integer[2];
            Object[] objectArray3 = objectArray2;
            objectArray2[0] = 1;
            objectArray3[1] = it.getShown().size();
            Iterable list$iv$iv = CollectionsKt.listOf((Object[])objectArray3);
            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)object);
        }
        return CollectionsKt.plus((Collection)collection2, (Iterable)((List)var1_2));
    }

    /*
     * WARNING - void declaration
     */
    public static ProfileCursor clamp(ProfileCursor cursor, List<Integer> sizes) {
        void var2_2;
        void var1_1;
        ProfileCursor profileCursor;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Intrinsics.checkNotNullParameter(sizes, (String)"sizes");
        int row = RangesKt.coerceIn((int)cursor.getRow(), (int)0, (int)CollectionsKt.getLastIndex(sizes));
        return new ProfileCursor(row, RangesKt.coerceIn((int)profileCursor.getCol(), (int)0, (int)RangesKt.coerceAtLeast((int)(((Number)var1_1.get((int)var2_2)).intValue() - 1), (int)0)));
    }

    /*
     * WARNING - void declaration
     */
    public final ProfileCursor move(ProfileCursor cursor, ProfileMove move2, List<Integer> sizes) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Intrinsics.checkNotNullParameter((Object)((Object)move2), (String)"move");
        Intrinsics.checkNotNullParameter(sizes, (String)"sizes");
        ProfileCursor safe = ProfileGrid.clamp(cursor, sizes);
        switch (WhenMappings.$EnumSwitchMapping$0[var2_2.ordinal()]) {
            case 1: {
                return ProfileCursor.copy$default$1cc07dc(safe, 0, RangesKt.coerceAtLeast((int)(safe.getCol() - 1), (int)0), 1);
            }
            case 2: {
                return ProfileCursor.copy$default$1cc07dc(safe, 0, RangesKt.coerceAtMost((int)(safe.getCol() + 1), (int)(((Number)sizes.get(safe.getRow())).intValue() - 1)), 1);
            }
            case 3: {
                if (safe.getRow() == 0) {
                    return safe;
                }
                return ProfileGrid.clamp(new ProfileCursor(safe.getRow() - 1, safe.getCol()), sizes);
            }
            case 4: {
                void var3_3;
                void var1_1;
                if (safe.getRow() >= CollectionsKt.getLastIndex(sizes)) {
                    return safe;
                }
                return ProfileGrid.clamp(new ProfileCursor(safe.getRow() + 1, var1_1.getCol()), (List<Integer>)var3_3);
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static int shelfIndex(int row) {
        return (row - 2) / 2;
    }

    public static int headerRow(int shelfIndex) {
        int n;
        return 2 + (n << 1);
    }

    public final int postersRow(int shelfIndex) {
        int n = shelfIndex;
        return 2 + (n << 1) + 1;
    }

    public static boolean isHeaderRow(int row) {
        int n;
        return row >= 2 && (n - 2) % 2 == 0;
    }

    /*
     * WARNING - void declaration
     */
    public final int itemIndex(int row) {
        void var1_1;
        if (row < 2) {
            return row;
        }
        return 2 + (var1_1 - 2) / 2;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ProfileMove.values().length];
            try {
                nArray[ProfileMove.Left.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileMove.Right.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileMove.Up.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileMove.Down.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

