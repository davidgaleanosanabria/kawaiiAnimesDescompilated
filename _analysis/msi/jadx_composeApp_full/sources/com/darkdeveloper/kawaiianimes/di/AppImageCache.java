package com.darkdeveloper.kawaiianimes.di;

import androidx.compose.runtime.internal.StabilityInferred;
import coil3.ImageLoader;
import coil3.memory.MemoryCache;
import com.darkdeveloper.kawaiianimes.data.cache.CacheBudget;
import com.darkdeveloper.kawaiianimes.data.cache.CacheLock;
import com.darkdeveloper.kawaiianimes.data.cache.ResizableImageDiskCache;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Path;

/* JADX INFO: compiled from: AppImageCache.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/AppImageCache.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0007J\u000e\u0010\u0017\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/di/AppImageCache;", "", "<init>", "()V", "lock", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheLock;", "limitBytes", "", "cache", "Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache;", "loader", "Lcoil3/ImageLoader;", "getLoader", "()Lcoil3/ImageLoader;", "setLoader", "(Lcoil3/ImageLoader;)V", "create", "directory", "Lokio/Path;", "setLimit", "", "bytes", "sizeBytes", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAppImageCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppImageCache.kt\ncom/darkdeveloper/kawaiianimes/di/AppImageCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
public final class AppImageCache {
    public static final AppImageCache INSTANCE = new AppImageCache();
    private static final CacheLock lock = new CacheLock();
    private static long limitBytes;
    private static ResizableImageDiskCache cache;
    private static ImageLoader loader;

    @JvmField
    private static int $stable;

    private AppImageCache() {
    }

    static {
        CacheBudget.Companion companion = CacheBudget.INSTANCE;
        limitBytes = CacheBudget.Companion.fromMb(300).getImageBytes();
    }

    private static ImageLoader getLoader() {
        return loader;
    }

    public static void setLoader(ImageLoader imageLoader) {
        loader = imageLoader;
    }

    public static ResizableImageDiskCache create(Path directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        return (ResizableImageDiskCache) lock.withLock(() -> {
            return create$lambda$0(r1);
        });
    }

    private static final ResizableImageDiskCache create$lambda$0(Path $directory) {
        ResizableImageDiskCache resizableImageDiskCache = cache;
        if (resizableImageDiskCache != null) {
            return resizableImageDiskCache;
        }
        ResizableImageDiskCache resizableImageDiskCache2 = new ResizableImageDiskCache($directory, limitBytes);
        cache = resizableImageDiskCache2;
        return resizableImageDiskCache2;
    }

    public static void setLimit(long bytes) {
        lock.withLock(() -> {
            return setLimit$lambda$0(r1);
        });
    }

    private static final Unit setLimit$lambda$0(long $bytes) {
        limitBytes = $bytes;
        ResizableImageDiskCache resizableImageDiskCache = cache;
        if (resizableImageDiskCache != null) {
            resizableImageDiskCache.resize($bytes);
        }
        return Unit.INSTANCE;
    }

    private static long sizeBytes() {
        return ((Number) lock.withLock(AppImageCache::sizeBytes$lambda$0)).longValue();
    }

    private static final long sizeBytes$lambda$0() {
        ResizableImageDiskCache resizableImageDiskCache = cache;
        if (resizableImageDiskCache != null) {
            return resizableImageDiskCache.getSize();
        }
        return 0L;
    }

    public static Object clear$72b156b5$6b16be3a() {
        ImageLoader imageLoader = loader;
        if (imageLoader != null) {
            MemoryCache memoryCache = imageLoader.getMemoryCache();
            if (memoryCache != null) {
                memoryCache.clear();
            }
        }
        lock.withLock(AppImageCache::clear$lambda$0);
        return Unit.INSTANCE;
    }

    private static final Unit clear$lambda$0() {
        ResizableImageDiskCache resizableImageDiskCache = cache;
        if (resizableImageDiskCache == null) {
            return null;
        }
        resizableImageDiskCache.clear();
        return Unit.INSTANCE;
    }
}
