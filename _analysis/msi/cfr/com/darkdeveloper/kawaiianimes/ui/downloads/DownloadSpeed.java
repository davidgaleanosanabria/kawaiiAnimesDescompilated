/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001d\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadSpeed;", "", "<init>", "()V", "estimatedTotal", "", "download", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "remainingBytes", "etaSeconds", "bytesPerSecond", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;D)Ljava/lang/Long;", "MIN_PROGRESS_FOR_ESTIMATE", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadSpeed {
    public static final DownloadSpeed INSTANCE = new DownloadSpeed();
    private static final float MIN_PROGRESS_FOR_ESTIMATE = 0.02f;
    @JvmField
    private static int $stable;

    private DownloadSpeed() {
    }

    public static long estimatedTotal(DownloadedEpisode download2) {
        Intrinsics.checkNotNullParameter((Object)download2, (String)"download");
        if (download2.getDownloadStatus() == DownloadStatus.COMPLETED) {
            return download2.getTotalBytes();
        }
        if (download2.getDownloadedBytes() > 0L && download2.getDownloadProgress() >= 0.02f) {
            DownloadedEpisode downloadedEpisode;
            return (long)((double)download2.getDownloadedBytes() / (double)downloadedEpisode.getDownloadProgress());
        }
        return 0L;
    }

    /*
     * WARNING - void declaration
     */
    public final long remainingBytes(DownloadedEpisode download2) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)download2, (String)"download");
        return RangesKt.coerceAtLeast((long)(DownloadSpeed.estimatedTotal(download2) - var1_1.getDownloadedBytes()), (long)0L);
    }

    /*
     * WARNING - void declaration
     */
    public final Long etaSeconds(DownloadedEpisode download2, double bytesPerSecond) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)download2, (String)"download");
        long remaining = this.remainingBytes((DownloadedEpisode)var1_1);
        if (bytesPerSecond <= 0.0 || remaining <= 0L) {
            return null;
        }
        return (long)((double)remaining / var2_2);
    }
}

