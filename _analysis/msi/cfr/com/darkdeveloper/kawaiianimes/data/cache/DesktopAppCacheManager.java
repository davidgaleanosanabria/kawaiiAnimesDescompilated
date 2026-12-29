/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  coil3.PlatformContext
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 */
package com.darkdeveloper.kawaiianimes.data.cache;

import androidx.compose.runtime.internal.StabilityInferred;
import coil3.PlatformContext;
import com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager;
import com.darkdeveloper.kawaiianimes.data.cache.CacheBudget;
import com.darkdeveloper.kawaiianimes.data.cache.CacheUsage;
import com.darkdeveloper.kawaiianimes.data.cache.ResizableImageDiskCache;
import com.darkdeveloper.kawaiianimes.di.AppImageCache;
import com.darkdeveloper.kawaiianimes.di.CoilSetup_desktopKt;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopEpisodeCache;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u000f\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\b\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cache/DesktopAppCacheManager;", "Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;", "<init>", "()V", "images", "Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache;", "usage", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setTotalLimit", "", "sizeMb", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearEpisodes", "clearApp", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopAppCacheManager
implements AppCacheManager {
    @JvmField
    private static int $stable;

    private static ResizableImageDiskCache images() {
        return AppImageCache.create(CoilSetup_desktopKt.kawaiiImageCacheDirectory(PlatformContext.INSTANCE));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object usage(Continuation<? super CacheUsage> $completion) {
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super CacheUsage>, Object>(this, null){
            private int label;
            private /* synthetic */ DesktopAppCacheManager this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return new CacheUsage(DesktopEpisodeCache.INSTANCE.getCache().sizeBytes(), DesktopAppCacheManager.access$images(this.this$0).getSize());
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super CacheUsage> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object setTotalLimit(int sizeMb, Continuation<? super Unit> $completion) {
        void var2_2;
        void var1_1;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((int)var1_1, this, null){
            private int label;
            private /* synthetic */ int $sizeMb;
            private /* synthetic */ DesktopAppCacheManager this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$sizeMb = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                if (!AppSettings.Companion.getCACHE_OPTIONS_MB().contains(Boxing.boxInt((int)this.$sizeMb))) {
                    $result = "Failed requirement.";
                    throw new IllegalArgumentException($result.toString());
                }
                CacheBudget budget = CacheBudget.Companion.fromMb(this.$sizeMb);
                AppImageCache.setLimit(budget.getImageBytes());
                DesktopAppCacheManager.access$images(this.this$0);
                DesktopEpisodeCache.INSTANCE.setLimit(var1_1.getVideoBytes());
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var2_2);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object clearEpisodes(Continuation<? super Unit> $completion) {
        void var1_1;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            private int label;
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                DesktopEpisodeCache.INSTANCE.getCache().clear();
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var1_1);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object clearApp(Continuation<? super Unit> $completion) {
        void var1_1;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ DesktopAppCacheManager this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        DesktopAppCacheManager.access$images(this.this$0);
                        Continuation cfr_ignored_0 = (Continuation)this;
                        this.label = 1;
                        if (AppImageCache.clear$72b156b5$6b16be3a() != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var1_1);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ ResizableImageDiskCache access$images(DesktopAppCacheManager $this) {
        return AppImageCache.create(CoilSetup_desktopKt.kawaiiImageCacheDirectory(PlatformContext.INSTANCE));
    }
}

