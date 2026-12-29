/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  coil3.ImageLoader
 *  coil3.ImageLoader$Builder
 *  coil3.PlatformContext
 *  coil3.disk.DiskCache
 *  coil3.memory.MemoryCache
 *  coil3.memory.MemoryCache$Builder
 *  coil3.request.ImageRequestsKt
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.di;

import coil3.ImageLoader;
import coil3.PlatformContext;
import coil3.disk.DiskCache;
import coil3.memory.MemoryCache;
import coil3.request.ImageRequestsKt;
import com.darkdeveloper.kawaiianimes.di.AppImageCache;
import com.darkdeveloper.kawaiianimes.di.CoilSetup_desktopKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\u0004"}, d2={"createKawaiiImageLoader", "Lcoil3/ImageLoader;", "context", "Lcoil3/PlatformContext;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nCoilSetup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoilSetup.kt\ncom/darkdeveloper/kawaiianimes/di/CoilSetupKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
public final class CoilSetupKt {
    /*
     * WARNING - void declaration
     */
    public static final ImageLoader createKawaiiImageLoader(PlatformContext context) {
        void var1_1;
        PlatformContext platformContext;
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        platformContext = ImageRequestsKt.crossfade((ImageLoader.Builder)new ImageLoader.Builder(context).memoryCache(() -> CoilSetupKt.createKawaiiImageLoader$lambda$0(context)).diskCache(() -> CoilSetupKt.createKawaiiImageLoader$lambda$1(platformContext)), (boolean)true).build();
        ImageLoader it = platformContext;
        AppImageCache.setLoader((ImageLoader)var1_1);
        return platformContext;
    }

    private static final MemoryCache createKawaiiImageLoader$lambda$0(PlatformContext $context) {
        PlatformContext platformContext;
        return new MemoryCache.Builder().maxSizePercent(platformContext, 0.25).build();
    }

    private static final DiskCache createKawaiiImageLoader$lambda$1(PlatformContext $context) {
        PlatformContext platformContext;
        return AppImageCache.create(CoilSetup_desktopKt.kawaiiImageCacheDirectory(platformContext));
    }
}

