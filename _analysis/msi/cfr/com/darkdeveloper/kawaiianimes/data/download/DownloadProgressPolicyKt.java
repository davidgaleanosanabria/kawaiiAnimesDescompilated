/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.data.download;

import com.darkdeveloper.kawaiianimes.data.download.PersistedDownloadProgress;
import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0000\u00a8\u0006\b"}, d2={"reconcilePersistedDownloadProgress", "Lcom/darkdeveloper/kawaiianimes/data/download/PersistedDownloadProgress;", "persistedProgress", "", "persistedBytes", "", "reportedProgress", "reportedBytes", "KawaiiAnimesKMP:composeApp"})
public final class DownloadProgressPolicyKt {
    /*
     * WARNING - void declaration
     */
    private static PersistedDownloadProgress reconcilePersistedDownloadProgress(double persistedProgress, long persistedBytes, double reportedProgress, long reportedBytes) {
        boolean bl = persistedBytes > 0L && reportedBytes == 0L && reportedProgress <= 0.0;
        if (bl) {
            void var2_1;
            double d;
            return new PersistedDownloadProgress(d, (long)var2_1);
        }
        return new PersistedDownloadProgress(reportedProgress, reportedBytes);
    }
}

