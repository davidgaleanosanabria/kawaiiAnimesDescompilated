package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.input.key.Key;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppearanceEditorState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceNav.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ,\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0014H\u0002Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceNav;", "", "<init>", "()V", "next", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "cursor", "key", "Landroidx/compose/ui/input/key/Key;", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "columns", "", "lastFrame", "next-HW1-e58", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;JLcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;II)Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "clampControl", "row", "col", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class AppearanceNav {
    public static final AppearanceNav INSTANCE = new AppearanceNav();

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: AppearanceEditorState.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceNav$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppearanceZone.values().length];
            try {
                iArr[AppearanceZone.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppearanceZone.Frames.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppearanceZone.Controls.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppearanceZone.Footer.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AppearanceNav() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Not initialized variable reg: 4, insn: MOVE (r3 I:??) = (r4 I:??), block:B:67:0x01a7 */
    /* JADX WARN: Not initialized variable reg: 4, insn: MOVE (r3 I:??) = (r4 I:??), block:B:97:0x026a */
    /* JADX INFO: renamed from: next-HW1-e58, reason: not valid java name */
    public final AppearanceCursor m1729nextHW1e58(AppearanceCursor cursor, long key, AppearanceLayout layout, int columns, int lastFrame) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(layout, "layout");
        List<List<AppearanceControl>> controlRows = layout.getControlRows();
        int frameCount = layout.getFrames().size();
        switch (WhenMappings.$EnumSwitchMapping$0[cursor.getZone().ordinal()]) {
            case 1:
                if (!Key.equals-impl0(key, Key.Companion.getDirectionRight-EK5gGoQ()) && !Key.equals-impl0(key, Key.Companion.getDirectionDown-EK5gGoQ())) {
                    return cursor;
                }
                AppearanceCursor.Companion companion = AppearanceCursor.INSTANCE;
                return AppearanceCursor.Companion.frame(RangesKt.coerceIn(lastFrame, 0, frameCount - 1));
            case 2:
                int index = cursor.getCol();
                int column = index % columns;
                if (Key.equals-impl0(key, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                    if (column <= 0) {
                        return layout.getPhoto() != null ? new AppearanceCursor(AppearanceZone.Photo, 0, 0) : cursor;
                    }
                    AppearanceCursor.Companion companion2 = AppearanceCursor.INSTANCE;
                    return AppearanceCursor.Companion.frame(index - 1);
                }
                if (Key.equals-impl0(key, Key.Companion.getDirectionRight-EK5gGoQ())) {
                    if (column >= columns - 1 || index + 1 >= frameCount) {
                        return !controlRows.isEmpty() ? new AppearanceCursor(AppearanceZone.Controls, 0, 0) : cursor;
                    }
                    AppearanceCursor.Companion companion3 = AppearanceCursor.INSTANCE;
                    return AppearanceCursor.Companion.frame(index + 1);
                }
                if (Key.equals-impl0(key, Key.Companion.getDirectionUp-EK5gGoQ())) {
                    if (index - columns < 0) {
                        return cursor;
                    }
                    AppearanceCursor.Companion companion4 = AppearanceCursor.INSTANCE;
                    return AppearanceCursor.Companion.frame(index - columns);
                }
                if (Key.equals-impl0(key, Key.Companion.getDirectionDown-EK5gGoQ())) {
                    if (index + columns < frameCount) {
                        AppearanceCursor.Companion companion5 = AppearanceCursor.INSTANCE;
                        return AppearanceCursor.Companion.frame(index + columns);
                    }
                    if (index / columns >= (frameCount - 1) / columns) {
                        return new AppearanceCursor(AppearanceZone.Footer, 0, CollectionsKt.getLastIndex(layout.getFooter()));
                    }
                    AppearanceCursor.Companion companion6 = AppearanceCursor.INSTANCE;
                    return AppearanceCursor.Companion.frame(frameCount - 1);
                }
                return cursor;
            case 3:
                List list = (List) CollectionsKt.getOrNull(controlRows, cursor.getRow());
                int rowSize = list != null ? list.size() : 1;
                if (Key.equals-impl0(key, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                    if (cursor.getCol() > 0) {
                        return AppearanceCursor.copy$default$46ec6d9a(cursor, null, 0, cursor.getCol() - 1, 3);
                    }
                    AppearanceCursor.Companion companion7 = AppearanceCursor.INSTANCE;
                    return AppearanceCursor.Companion.frame(RangesKt.coerceIn(lastFrame, 0, frameCount - 1));
                }
                if (Key.equals-impl0(key, Key.Companion.getDirectionRight-EK5gGoQ())) {
                    return AppearanceCursor.copy$default$46ec6d9a(cursor, null, 0, RangesKt.coerceAtMost(cursor.getCol() + 1, rowSize - 1), 3);
                }
                if (Key.equals-impl0(key, Key.Companion.getDirectionUp-EK5gGoQ())) {
                    return cursor.getRow() > 0 ? clampControl(cursor.getRow() - 1, cursor.getCol(), controlRows) : cursor;
                }
                if (Key.equals-impl0(key, Key.Companion.getDirectionDown-EK5gGoQ())) {
                    return cursor.getRow() < CollectionsKt.getLastIndex(controlRows) ? clampControl(cursor.getRow() + 1, cursor.getCol(), controlRows) : new AppearanceCursor(AppearanceZone.Footer, 0, CollectionsKt.getLastIndex(layout.getFooter()));
                }
                return cursor;
            case 4:
                if (Key.equals-impl0(key, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                    return AppearanceCursor.copy$default$46ec6d9a(cursor, null, 0, RangesKt.coerceAtLeast(cursor.getCol() - 1, 0), 3);
                }
                if (Key.equals-impl0(key, Key.Companion.getDirectionRight-EK5gGoQ())) {
                    return AppearanceCursor.copy$default$46ec6d9a(cursor, null, 0, RangesKt.coerceAtMost(cursor.getCol() + 1, CollectionsKt.getLastIndex(layout.getFooter())), 3);
                }
                if (!Key.equals-impl0(key, Key.Companion.getDirectionUp-EK5gGoQ())) {
                    return cursor;
                }
                if (!controlRows.isEmpty()) {
                    return clampControl(CollectionsKt.getLastIndex(controlRows), 0, controlRows);
                }
                AppearanceCursor.Companion companion8 = AppearanceCursor.INSTANCE;
                return AppearanceCursor.Companion.frame(RangesKt.coerceIn(lastFrame, 0, frameCount - 1));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static AppearanceCursor clampControl(int row, int col, List<? extends List<AppearanceControl>> rows) {
        return new AppearanceCursor(AppearanceZone.Controls, row, RangesKt.coerceAtMost(col, RangesKt.coerceAtLeast(rows.get(row).size() - 1, 0)));
    }
}
