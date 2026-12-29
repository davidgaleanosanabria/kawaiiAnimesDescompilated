package com.darkdeveloper.kawaiianimes.data.download;

import kotlin.Metadata;

/* JADX INFO: compiled from: DownloadProgressPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/DownloadProgressPolicyKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¨\u0006\b"}, d2 = {"reconcilePersistedDownloadProgress", "Lcom/darkdeveloper/kawaiianimes/data/download/PersistedDownloadProgress;", "persistedProgress", "", "persistedBytes", "", "reportedProgress", "reportedBytes", "KawaiiAnimesKMP:composeApp"})
public final class DownloadProgressPolicyKt {
    private static PersistedDownloadProgress reconcilePersistedDownloadProgress(double persistedProgress, long persistedBytes, double reportedProgress, long reportedBytes) {
        if (persistedBytes > 0 && reportedBytes == 0 && reportedProgress <= 0.0d) {
            return new PersistedDownloadProgress(persistedProgress, persistedBytes);
        }
        return new PersistedDownloadProgress(reportedProgress, reportedBytes);
    }
}
