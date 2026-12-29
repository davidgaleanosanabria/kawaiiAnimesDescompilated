package com.darkdeveloper.kawaiianimes.data.cache;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CacheSettingsObserver.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver;", "", "settings", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "cache", "Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "close", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class CacheSettingsObserver {
    private final CoroutineScope scope;

    @JvmField
    private static int $stable;

    public CacheSettingsObserver(AppSettingsRepository settings, AppCacheManager cache) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(settings, cache, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cache.CacheSettingsObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: CacheSettingsObserver.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "CacheSettingsObserver.kt", l = {18}, nl = {23}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cache.CacheSettingsObserver$1", v = 2)
    @SourceDebugExtension({"SMAP\nCacheSettingsObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheSettingsObserver.kt\ncom/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,27:1\n49#2:28\n51#2:32\n45#3:29\n49#3:31\n105#4:30\n*S KotlinDebug\n*F\n+ 1 CacheSettingsObserver.kt\ncom/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver$1\n*L\n18#1:28\n18#1:32\n18#1:29\n18#1:31\n18#1:30\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ AppSettingsRepository $settings;
        private /* synthetic */ AppCacheManager $cache;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AppSettingsRepository $settings, AppCacheManager $cache, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$settings = $settings;
            this.$cache = $cache;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.$settings, this.$cache, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cache.CacheSettingsObserver$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: CacheSettingsObserver.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver$1$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        @SourceDebugExtension({"SMAP\nCacheSettingsObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheSettingsObserver.kt\ncom/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver$1$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,27:1\n164#2,2:28\n166#2:39\n31#3,9:30\n*S KotlinDebug\n*F\n+ 1 CacheSettingsObserver.kt\ncom/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver$1$2\n*L\n21#1:28,2\n21#1:39\n21#1:30,9\n*E\n"})
        static final class AnonymousClass2<T> implements FlowCollector {
            private /* synthetic */ AppCacheManager $cache;

            AnonymousClass2(AppCacheManager $cache) {
                this.$cache = $cache;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0024  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v27 */
            /* JADX WARN: Type inference failed for: r0v37 */
            /* JADX WARN: Type inference failed for: r0v38 */
            /* JADX WARN: Type inference failed for: r0v7, types: [int] */
            public final Object emit(int i, Continuation<? super Unit> continuation) {
                CacheSettingsObserver$1$2$emit$1 cacheSettingsObserver$1$2$emit$1;
                if (continuation instanceof CacheSettingsObserver$1$2$emit$1) {
                    CacheSettingsObserver$1$2$emit$1 cacheSettingsObserver$1$2$emit$2 = (CacheSettingsObserver$1$2$emit$1) continuation;
                    cacheSettingsObserver$1$2$emit$1 = cacheSettingsObserver$1$2$emit$2;
                    if ((cacheSettingsObserver$1$2$emit$2.label & Integer.MIN_VALUE) != 0) {
                        cacheSettingsObserver$1$2$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        cacheSettingsObserver$1$2$emit$1 = new CacheSettingsObserver$1$2$emit$1(this, continuation);
                    }
                } else {
                    cacheSettingsObserver$1$2$emit$1 = new CacheSettingsObserver$1$2$emit$1(this, continuation);
                }
                Object obj = cacheSettingsObserver$1$2$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ?? r0 = cacheSettingsObserver$1$2$emit$1.label;
                try {
                    switch (r0) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            AppCacheManager appCacheManager = this.$cache;
                            CacheSettingsObserver$1$2$emit$1 cacheSettingsObserver$1$2$emit$3 = cacheSettingsObserver$1$2$emit$1;
                            cacheSettingsObserver$1$2$emit$3.I$0 = i;
                            cacheSettingsObserver$1$2$emit$1.label = 1;
                            Object totalLimit = appCacheManager.setTotalLimit(i, cacheSettingsObserver$1$2$emit$3);
                            r0 = totalLimit;
                            if (totalLimit == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            int i2 = cacheSettingsObserver$1$2$emit$1.I$0;
                            Object obj2 = obj;
                            ResultKt.throwOnFailure(obj2);
                            r0 = obj2;
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (CancellationException e) {
                    throw r0;
                } catch (Exception e2) {
                    BaseLogger baseLoggerWithTag = Logger.Companion.withTag("AppCache");
                    baseLoggerWithTag.getTag();
                    baseLoggerWithTag.getConfig().getMinSeverity().compareTo(Severity.Error);
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit(((Number) value).intValue(), (Continuation<? super Unit>) $completion);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.distinctUntilChanged(new CacheSettingsObserver$1$invokeSuspend$$inlined$map$1(this.$settings.observeSettings())).collect(new AnonymousClass2(this.$cache), (Continuation) this) == coroutine_suspended) {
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

    public final void close() {
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
    }
}
