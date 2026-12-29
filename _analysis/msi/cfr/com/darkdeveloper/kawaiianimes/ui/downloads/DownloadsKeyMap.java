/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.input.key.Key
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.input.key.Key;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsCommand;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsKeyMap;", "", "<init>", "()V", "resolve", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCommand;", "key", "Landroidx/compose/ui/input/key/Key;", "shift", "", "resolve-odU-Sow", "(JZ)Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsCommand;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadsKeyMap {
    public static final DownloadsKeyMap INSTANCE = new DownloadsKeyMap();
    @JvmField
    private static int $stable;

    private DownloadsKeyMap() {
    }

    /*
     * WARNING - void declaration
     */
    public static DownloadsCommand resolve-odU-Sow(long key, boolean shift) {
        long l = key;
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            return DownloadsCommand.Up;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            return DownloadsCommand.Down;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            return DownloadsCommand.Left;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            return DownloadsCommand.Right;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
            return DownloadsCommand.Activate;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            return DownloadsCommand.Toggle;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDelete-EK5gGoQ())) {
            if (shift) {
                return DownloadsCommand.DeleteAll;
            }
            return DownloadsCommand.Delete;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getD-EK5gGoQ())) {
            return DownloadsCommand.Delete;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getV-EK5gGoQ())) {
            return DownloadsCommand.DeleteWatched;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getX-EK5gGoQ())) {
            return DownloadsCommand.DeleteAll;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getP-EK5gGoQ())) {
            return DownloadsCommand.PauseAll;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getR-EK5gGoQ())) {
            return DownloadsCommand.ResumeAll;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
            void var2_1;
            if (var2_1 != false) {
                return DownloadsCommand.PreviousFilter;
            }
            return DownloadsCommand.NextFilter;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            return DownloadsCommand.Back;
        }
        return null;
    }

    private static /* synthetic */ DownloadsCommand resolve-odU-Sow$default$1b5d3866(DownloadsKeyMap downloadsKeyMap, long l, boolean bl, int n) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return DownloadsKeyMap.resolve-odU-Sow(l, bl);
    }
}

