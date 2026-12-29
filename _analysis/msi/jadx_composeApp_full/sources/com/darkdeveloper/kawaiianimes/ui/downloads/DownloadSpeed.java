package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DownloadSpeed.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadSpeed.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001d\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadSpeed;", "", "<init>", "()V", "estimatedTotal", "", "download", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "remainingBytes", "etaSeconds", "bytesPerSecond", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;D)Ljava/lang/Long;", "MIN_PROGRESS_FOR_ESTIMATE", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DownloadSpeed {
    public static final DownloadSpeed INSTANCE = new DownloadSpeed();
    private static final float MIN_PROGRESS_FOR_ESTIMATE = 0.02f;

    @JvmField
    private static int $stable;

    private DownloadSpeed() {
    }

    public static long estimatedTotal(DownloadedEpisode download) {
        Intrinsics.checkNotNullParameter(download, "download");
        if (download.getDownloadStatus() == DownloadStatus.COMPLETED) {
            return download.getTotalBytes();
        }
        if (download.getDownloadedBytes() > 0 && download.getDownloadProgress() >= MIN_PROGRESS_FOR_ESTIMATE) {
            return (long) (download.getDownloadedBytes() / ((double) download.getDownloadProgress()));
        }
        return 0L;
    }

    public final long remainingBytes(DownloadedEpisode download) {
        Intrinsics.checkNotNullParameter(download, "download");
        return RangesKt.coerceAtLeast(estimatedTotal(download) - download.getDownloadedBytes(), 0L);
    }

    public final Long etaSeconds(DownloadedEpisode download, double bytesPerSecond) {
        Intrinsics.checkNotNullParameter(download, "download");
        long remaining = remainingBytes(download);
        if (bytesPerSecond <= 0.0d || remaining <= 0) {
            return null;
        }
        return Long.valueOf((long) (remaining / bytesPerSecond));
    }
}
