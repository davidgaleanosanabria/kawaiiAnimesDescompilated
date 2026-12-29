/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CheckCircleKt
 *  androidx.compose.material.icons.rounded.DownloadKt
 *  androidx.compose.material.icons.rounded.ErrorOutlineKt
 *  androidx.compose.material.icons.rounded.HourglassTopKt
 *  androidx.compose.material.icons.rounded.PauseCircleKt
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.ErrorOutlineKt;
import androidx.compose.material.icons.rounded.HourglassTopKt;
import androidx.compose.material.icons.rounded.PauseCircleKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017R\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsPalette;", "", "<init>", "()V", "Page", "Landroidx/compose/ui/graphics/Color;", "getPage-0d7_KjU", "()J", "J", "Card", "getCard-0d7_KjU", "Running", "getRunning-0d7_KjU", "Queued", "getQueued-0d7_KjU", "Paused", "getPaused-0d7_KjU", "Failed", "getFailed-0d7_KjU", "Done", "getDone-0d7_KjU", "color", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "color-vNxB06k", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;)J", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadsPalette {
    public static final DownloadsPalette INSTANCE = new DownloadsPalette();
    private static final long Page = ColorKt.Color((long)4278782220L);
    private static final long Card = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.055f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
    private static final long Running = ColorKt.Color((long)4280923894L);
    private static final long Queued = ColorKt.Color((long)4287669422L);
    private static final long Paused = ColorKt.Color((long)4294948685L);
    private static final long Failed = ColorKt.Color((long)4293874512L);
    private static final long Done = ColorKt.Color((long)4284922730L);
    @JvmField
    private static int $stable;

    private DownloadsPalette() {
    }

    public static long getPage-0d7_KjU() {
        return Page;
    }

    public static long getCard-0d7_KjU() {
        return Card;
    }

    public static long getRunning-0d7_KjU() {
        return Running;
    }

    public static long getQueued-0d7_KjU() {
        return Queued;
    }

    public static long getPaused-0d7_KjU() {
        return Paused;
    }

    public static long getFailed-0d7_KjU() {
        return Failed;
    }

    public static long getDone-0d7_KjU() {
        return Done;
    }

    public static long color-vNxB06k(DownloadStatus status) {
        DownloadStatus downloadStatus;
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        switch (WhenMappings.$EnumSwitchMapping$0[downloadStatus.ordinal()]) {
            case 1: 
            case 2: {
                return Running;
            }
            case 3: {
                return Queued;
            }
            case 4: {
                return Paused;
            }
            case 5: {
                return Failed;
            }
            case 6: {
                return Done;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static ImageVector icon(DownloadStatus status) {
        DownloadStatus downloadStatus;
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        switch (WhenMappings.$EnumSwitchMapping$0[downloadStatus.ordinal()]) {
            case 1: 
            case 2: {
                return DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 3: {
                return HourglassTopKt.getHourglassTop((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 4: {
                return PauseCircleKt.getPauseCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 5: {
                return ErrorOutlineKt.getErrorOutline((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 6: {
                return CheckCircleKt.getCheckCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DownloadStatus.values().length];
            try {
                nArray[DownloadStatus.DOWNLOADING.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PENDING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.QUEUED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PAUSED.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.FAILED.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.COMPLETED.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

