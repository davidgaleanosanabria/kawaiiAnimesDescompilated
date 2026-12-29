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

/* JADX INFO: compiled from: DownloadsPalette.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsPalette.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsPalette;", "", "<init>", "()V", "Page", "Landroidx/compose/ui/graphics/Color;", "getPage-0d7_KjU", "()J", "J", "Card", "getCard-0d7_KjU", "Running", "getRunning-0d7_KjU", "Queued", "getQueued-0d7_KjU", "Paused", "getPaused-0d7_KjU", "Failed", "getFailed-0d7_KjU", "Done", "getDone-0d7_KjU", "color", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "color-vNxB06k", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;)J", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DownloadsPalette {
    public static final DownloadsPalette INSTANCE = new DownloadsPalette();
    private static final long Page = ColorKt.Color(4278782220L);
    private static final long Card = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.055f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
    private static final long Running = ColorKt.Color(4280923894L);
    private static final long Queued = ColorKt.Color(4287669422L);
    private static final long Paused = ColorKt.Color(4294948685L);
    private static final long Failed = ColorKt.Color(4293874512L);
    private static final long Done = ColorKt.Color(4284922730L);

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: DownloadsPalette.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsPalette$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DownloadStatus.values().length];
            try {
                iArr[DownloadStatus.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadStatus.QUEUED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DownloadStatus.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DownloadStatus.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DownloadStatus.COMPLETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DownloadsPalette() {
    }

    /* JADX INFO: renamed from: getPage-0d7_KjU, reason: not valid java name */
    public static long m1107getPage0d7_KjU() {
        return Page;
    }

    /* JADX INFO: renamed from: getCard-0d7_KjU, reason: not valid java name */
    public static long m1108getCard0d7_KjU() {
        return Card;
    }

    /* JADX INFO: renamed from: getRunning-0d7_KjU, reason: not valid java name */
    public static long m1109getRunning0d7_KjU() {
        return Running;
    }

    /* JADX INFO: renamed from: getQueued-0d7_KjU, reason: not valid java name */
    public static long m1110getQueued0d7_KjU() {
        return Queued;
    }

    /* JADX INFO: renamed from: getPaused-0d7_KjU, reason: not valid java name */
    public static long m1111getPaused0d7_KjU() {
        return Paused;
    }

    /* JADX INFO: renamed from: getFailed-0d7_KjU, reason: not valid java name */
    public static long m1112getFailed0d7_KjU() {
        return Failed;
    }

    /* JADX INFO: renamed from: getDone-0d7_KjU, reason: not valid java name */
    public static long m1113getDone0d7_KjU() {
        return Done;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: color-vNxB06k, reason: not valid java name */
    public static long m1114colorvNxB06k(DownloadStatus status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(status, "status");
        switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
            case 1:
            case 2:
                return Running;
            case 3:
                return Queued;
            case 4:
                return Paused;
            case 5:
                return Failed;
            case 6:
                return Done;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static ImageVector icon(DownloadStatus status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(status, "status");
        switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
            case 1:
            case 2:
                return DownloadKt.getDownload(Icons.Rounded.INSTANCE);
            case 3:
                return HourglassTopKt.getHourglassTop(Icons.Rounded.INSTANCE);
            case 4:
                return PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
            case 5:
                return ErrorOutlineKt.getErrorOutline(Icons.Rounded.INSTANCE);
            case 6:
                return CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
