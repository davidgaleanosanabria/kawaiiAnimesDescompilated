/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.input.key.Key
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.input.key.Key;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceControl;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceCursor;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceLayout;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceZone;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ,\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0014H\u0002\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceNav;", "", "<init>", "()V", "next", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "cursor", "key", "Landroidx/compose/ui/input/key/Key;", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "columns", "", "lastFrame", "next-HW1-e58", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;JLcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;II)Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "clampControl", "row", "col", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AppearanceNav {
    public static final AppearanceNav INSTANCE = new AppearanceNav();
    @JvmField
    private static int $stable;

    private AppearanceNav() {
    }

    /*
     * WARNING - void declaration
     */
    public final AppearanceCursor next-HW1-e58(AppearanceCursor cursor, long key, AppearanceLayout layout, int columns, int lastFrame) {
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Intrinsics.checkNotNullParameter((Object)layout, (String)"layout");
        List<List<AppearanceControl>> controlRows = layout.getControlRows();
        int frameCount = layout.getFrames().size();
        switch (WhenMappings.$EnumSwitchMapping$0[cursor.getZone().ordinal()]) {
            case 1: {
                long l = key;
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                    return AppearanceCursor.Companion.frame(RangesKt.coerceIn((int)lastFrame, (int)0, (int)(frameCount - 1)));
                }
                return cursor;
            }
            case 2: {
                int index = cursor.getCol();
                int column = index % columns;
                long l = key;
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                    if (column > 0) {
                        return AppearanceCursor.Companion.frame(index - 1);
                    }
                    if (layout.getPhoto() != null) {
                        return new AppearanceCursor(AppearanceZone.Photo, 0, 0);
                    }
                    return cursor;
                }
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                    if (column < columns - 1 && index + 1 < frameCount) {
                        return AppearanceCursor.Companion.frame(index + 1);
                    }
                    if (!((Collection)controlRows).isEmpty()) {
                        return new AppearanceCursor(AppearanceZone.Controls, 0, 0);
                    }
                    return cursor;
                }
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                    if (index - columns >= 0) {
                        return AppearanceCursor.Companion.frame(index - columns);
                    }
                    return cursor;
                }
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                    if (index + columns < frameCount) {
                        return AppearanceCursor.Companion.frame(index + columns);
                    }
                    if (index / columns < (frameCount - 1) / columns) {
                        return AppearanceCursor.Companion.frame(frameCount - 1);
                    }
                    return new AppearanceCursor(AppearanceZone.Footer, 0, CollectionsKt.getLastIndex(layout.getFooter()));
                }
                return cursor;
            }
            case 3: {
                List list = (List)CollectionsKt.getOrNull(controlRows, (int)cursor.getRow());
                int rowSize = list != null ? list.size() : 1;
                long l = key;
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                    if (cursor.getCol() > 0) {
                        return AppearanceCursor.copy$default$46ec6d9a(cursor, null, 0, cursor.getCol() - 1, 3);
                    }
                    return AppearanceCursor.Companion.frame(RangesKt.coerceIn((int)lastFrame, (int)0, (int)(frameCount - 1)));
                }
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                    return AppearanceCursor.copy$default$46ec6d9a(cursor, null, 0, RangesKt.coerceAtMost((int)(cursor.getCol() + 1), (int)(rowSize - 1)), 3);
                }
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                    if (cursor.getRow() > 0) {
                        return AppearanceNav.clampControl(cursor.getRow() - 1, cursor.getCol(), controlRows);
                    }
                    return cursor;
                }
                if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                    if (cursor.getRow() < CollectionsKt.getLastIndex(controlRows)) {
                        return AppearanceNav.clampControl(cursor.getRow() + 1, cursor.getCol(), controlRows);
                    }
                    return new AppearanceCursor(AppearanceZone.Footer, 0, CollectionsKt.getLastIndex(layout.getFooter()));
                }
                return cursor;
            }
            case 4: {
                void var1_1;
                void var2_2;
                void var9_11 = var2_2;
                if (Key.equals-impl0((long)var9_11, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                    return AppearanceCursor.copy$default$46ec6d9a(cursor, null, 0, RangesKt.coerceAtLeast((int)(cursor.getCol() - 1), (int)0), 3);
                }
                if (Key.equals-impl0((long)var9_11, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                    return AppearanceCursor.copy$default$46ec6d9a(cursor, null, 0, RangesKt.coerceAtMost((int)(cursor.getCol() + 1), (int)CollectionsKt.getLastIndex(layout.getFooter())), 3);
                }
                if (Key.equals-impl0((long)var9_11, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                    if (!((Collection)controlRows).isEmpty()) {
                        return AppearanceNav.clampControl(CollectionsKt.getLastIndex(controlRows), 0, controlRows);
                    }
                    return AppearanceCursor.Companion.frame(RangesKt.coerceIn((int)lastFrame, (int)0, (int)(frameCount - 1)));
                }
                return var1_1;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static AppearanceCursor clampControl(int row, int col, List<? extends List<AppearanceControl>> rows) {
        int n;
        void var2_2;
        void var1_1;
        return new AppearanceCursor(AppearanceZone.Controls, row, RangesKt.coerceAtMost((int)var1_1, (int)RangesKt.coerceAtLeast((int)(((List)var2_2.get(n)).size() - 1), (int)0)));
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AppearanceZone.values().length];
            try {
                nArray[AppearanceZone.Photo.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceZone.Frames.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceZone.Controls.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AppearanceZone.Footer.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

