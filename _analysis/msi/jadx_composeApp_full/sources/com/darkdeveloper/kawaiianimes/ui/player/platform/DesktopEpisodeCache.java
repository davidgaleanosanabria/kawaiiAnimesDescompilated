package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.cache.CacheBudget;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopEpisodeCache.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopEpisodeCache.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopEpisodeCache;", "", "<init>", "()V", "limitBytes", "", "instance", "Lkotlin/Lazy;", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache;", "cache", "getCache", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache;", "setLimit", "", "bytes", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopEpisodeCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopEpisodeCache.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopEpisodeCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,19:1\n1#2:20\n*E\n"})
public final class DesktopEpisodeCache {
    public static final DesktopEpisodeCache INSTANCE = new DesktopEpisodeCache();
    private static long limitBytes;
    private static final Lazy<DesktopHlsProxy.SegmentDiskCache> instance;

    @JvmField
    private static int $stable;

    private DesktopEpisodeCache() {
    }

    static {
        CacheBudget.Companion companion = CacheBudget.INSTANCE;
        limitBytes = CacheBudget.Companion.fromMb(300).getVideoBytes();
        instance = LazyKt.lazy(DesktopEpisodeCache::instance$lambda$0);
    }

    private static final DesktopHlsProxy.SegmentDiskCache instance$lambda$0() {
        DesktopAppDirs desktopAppDirs = DesktopAppDirs.INSTANCE;
        return new DesktopHlsProxy.SegmentDiskCache(new File(DesktopAppDirs.getAppDir(), "hls_stream_cache"), limitBytes);
    }

    public final DesktopHlsProxy.SegmentDiskCache getCache() {
        DesktopHlsProxy.SegmentDiskCache segmentDiskCache;
        synchronized (this) {
            segmentDiskCache = (DesktopHlsProxy.SegmentDiskCache) instance.getValue();
        }
        return segmentDiskCache;
    }

    public final void setLimit(long bytes) {
        synchronized (this) {
            try {
                if (!(bytes > 0)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                limitBytes = bytes;
                if (instance.isInitialized()) {
                    ((DesktopHlsProxy.SegmentDiskCache) instance.getValue()).setLimit(bytes);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
