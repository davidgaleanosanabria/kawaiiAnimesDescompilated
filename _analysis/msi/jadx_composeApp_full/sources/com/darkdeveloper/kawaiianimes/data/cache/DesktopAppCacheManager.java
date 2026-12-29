package com.darkdeveloper.kawaiianimes.data.cache;

import androidx.compose.runtime.internal.StabilityInferred;
import coil3.PlatformContext;
import com.darkdeveloper.kawaiianimes.di.AppImageCache;
import com.darkdeveloper.kawaiianimes.di.CoilSetup_desktopKt;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopEpisodeCache;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DesktopAppCacheManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/DesktopAppCacheManager.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\bJ\u000e\u0010\u000f\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\bÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cache/DesktopAppCacheManager;", "Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;", "<init>", "()V", "images", "Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache;", "usage", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setTotalLimit", "", "sizeMb", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearEpisodes", "clearApp", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppCacheManager implements AppCacheManager {

    @JvmField
    private static int $stable;

    @Override // com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager
    public final /* bridge */ boolean getSupportsEpisodeCache() {
        return super.getSupportsEpisodeCache();
    }

    private static ResizableImageDiskCache images() {
        AppImageCache appImageCache = AppImageCache.INSTANCE;
        return AppImageCache.create(CoilSetup_desktopKt.kawaiiImageCacheDirectory(PlatformContext.INSTANCE));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cache.DesktopAppCacheManager$usage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopAppCacheManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/DesktopAppCacheManager$usage$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopAppCacheManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cache.DesktopAppCacheManager$usage$2", v = 2)
    static final class C00602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CacheUsage>, Object> {
        private int label;

        C00602(Continuation<? super C00602> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopAppCacheManager.this.new C00602(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super CacheUsage> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return new CacheUsage(DesktopEpisodeCache.INSTANCE.getCache().sizeBytes(), DesktopAppCacheManager.access$images(DesktopAppCacheManager.this).getSize());
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager
    public final Object usage(Continuation<? super CacheUsage> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00602(null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cache.DesktopAppCacheManager$setTotalLimit$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopAppCacheManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/DesktopAppCacheManager$setTotalLimit$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopAppCacheManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cache.DesktopAppCacheManager$setTotalLimit$2", v = 2)
    static final class C00592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ int $sizeMb;
        private /* synthetic */ DesktopAppCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00592(int $sizeMb, DesktopAppCacheManager $receiver, Continuation<? super C00592> continuation) {
            super(2, continuation);
            this.$sizeMb = $sizeMb;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00592(this.$sizeMb, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            AppSettings.Companion companion = AppSettings.INSTANCE;
            if (!AppSettings.Companion.getCACHE_OPTIONS_MB().contains(Boxing.boxInt(this.$sizeMb))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            CacheBudget.Companion companion2 = CacheBudget.INSTANCE;
            CacheBudget budget = CacheBudget.Companion.fromMb(this.$sizeMb);
            AppImageCache appImageCache = AppImageCache.INSTANCE;
            AppImageCache.setLimit(budget.getImageBytes());
            DesktopAppCacheManager.access$images(this.this$0);
            DesktopEpisodeCache.INSTANCE.setLimit(budget.getVideoBytes());
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager
    public final Object setTotalLimit(int sizeMb, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C00592(sizeMb, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cache.DesktopAppCacheManager$clearEpisodes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopAppCacheManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/DesktopAppCacheManager$clearEpisodes$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopAppCacheManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cache.DesktopAppCacheManager$clearEpisodes$2", v = 2)
    static final class C00582 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C00582(Continuation<? super C00582> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00582(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            DesktopEpisodeCache.INSTANCE.getCache().clear();
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager
    public final Object clearEpisodes(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C00582(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cache.DesktopAppCacheManager$clearApp$2, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopAppCacheManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/DesktopAppCacheManager$clearApp$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopAppCacheManager.kt", l = {28}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cache.DesktopAppCacheManager$clearApp$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopAppCacheManager.this.new AnonymousClass2(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    DesktopAppCacheManager.access$images(DesktopAppCacheManager.this);
                    AppImageCache appImageCache = AppImageCache.INSTANCE;
                    this.label = 1;
                    if (AppImageCache.clear$72b156b5$6b16be3a() == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager
    public final Object clearApp(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static final /* synthetic */ ResizableImageDiskCache access$images(DesktopAppCacheManager $this) {
        AppImageCache appImageCache = AppImageCache.INSTANCE;
        return AppImageCache.create(CoilSetup_desktopKt.kawaiiImageCacheDirectory(PlatformContext.INSTANCE));
    }
}
