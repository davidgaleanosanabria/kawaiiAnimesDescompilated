package com.darkdeveloper.kawaiianimes.di;

import coil3.ImageLoader;
import coil3.PlatformContext;
import coil3.disk.DiskCache;
import coil3.memory.MemoryCache;
import coil3.request.ImageRequestsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CoilSetup.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/CoilSetupKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"createKawaiiImageLoader", "Lcoil3/ImageLoader;", "context", "Lcoil3/PlatformContext;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nCoilSetup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoilSetup.kt\ncom/darkdeveloper/kawaiianimes/di/CoilSetupKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
public final class CoilSetupKt {
    public static final ImageLoader createKawaiiImageLoader(PlatformContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageLoader it = ImageRequestsKt.crossfade(new ImageLoader.Builder(context).memoryCache(() -> {
            return createKawaiiImageLoader$lambda$0(r1);
        }).diskCache(() -> {
            return createKawaiiImageLoader$lambda$1(r1);
        }), true).build();
        AppImageCache appImageCache = AppImageCache.INSTANCE;
        AppImageCache.setLoader(it);
        return it;
    }

    private static final MemoryCache createKawaiiImageLoader$lambda$0(PlatformContext $context) {
        return new MemoryCache.Builder().maxSizePercent($context, 0.25d).build();
    }

    private static final DiskCache createKawaiiImageLoader$lambda$1(PlatformContext $context) {
        AppImageCache appImageCache = AppImageCache.INSTANCE;
        return AppImageCache.create(CoilSetup_desktopKt.kawaiiImageCacheDirectory($context));
    }
}
