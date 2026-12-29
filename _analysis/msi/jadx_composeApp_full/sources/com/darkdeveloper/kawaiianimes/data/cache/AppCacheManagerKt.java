package com.darkdeveloper.kawaiianimes.data.cache;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppCacheManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/AppCacheManagerKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"cacheSizeLabel", "", "sizeMb", "", "cacheUsageLabel", "bytes", "", "KawaiiAnimesKMP:composeApp"})
public final class AppCacheManagerKt {
    public static final String cacheSizeLabel(int sizeMb) {
        return sizeMb == 1024 ? "1 GB" : sizeMb + " MB";
    }

    public static final String cacheUsageLabel(long bytes) {
        if (bytes < 1048576) {
            return (RangesKt.coerceAtLeast(bytes, 0L) / 1024) + " KB";
        }
        int i = (bytes > 1073741824L ? 1 : (bytes == 1073741824L ? 0 : -1));
        return (bytes / 1048576) + " MB";
    }
}
