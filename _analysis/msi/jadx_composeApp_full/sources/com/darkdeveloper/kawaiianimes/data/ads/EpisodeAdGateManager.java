package com.darkdeveloper.kawaiianimes.data.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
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
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: EpisodeAdGateManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0018\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\rX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager;", "", "episodeRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "appSettingsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;)V", "log", "Lco/touchlab/kermit/Logger;", "rewardedEpisodes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "showAdNextOverride", "", "isAdRewarded", "episodeId", "shouldShowAdNext", "persistedValue", "markAdRewarded", "", "markAlternateTurnSkipped", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nEpisodeAdGateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeAdGateManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,76:1\n230#2,5:77\n71#3,2:82\n73#3:93\n31#4,9:84\n*S KotlinDebug\n*F\n+ 1 EpisodeAdGateManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager\n*L\n35#1:77,5\n38#1:82,2\n38#1:93\n38#1:84,9\n*E\n"})
public final class EpisodeAdGateManager {
    private final EpisodeRepository episodeRepository;
    private final AppSettingsRepository appSettingsRepository;
    private final ApplicationScope applicationScope;
    private final Logger log;
    private final MutableStateFlow<Set<Integer>> rewardedEpisodes;
    private final MutableStateFlow<Boolean> showAdNextOverride;

    @JvmField
    private static int $stable;

    public EpisodeAdGateManager(EpisodeRepository episodeRepository, AppSettingsRepository appSettingsRepository, ApplicationScope applicationScope) {
        Intrinsics.checkNotNullParameter(episodeRepository, "episodeRepository");
        Intrinsics.checkNotNullParameter(appSettingsRepository, "appSettingsRepository");
        Intrinsics.checkNotNullParameter(applicationScope, "applicationScope");
        this.episodeRepository = episodeRepository;
        this.appSettingsRepository = appSettingsRepository;
        this.applicationScope = applicationScope;
        this.log = Logger.Companion.withTag("EpisodeAdGateManager");
        this.rewardedEpisodes = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.showAdNextOverride = StateFlowKt.MutableStateFlow((Object) null);
    }

    public final boolean isAdRewarded(int episodeId) {
        return episodeId > 0 && ((Set) this.rewardedEpisodes.getValue()).contains(Integer.valueOf(episodeId));
    }

    public final boolean shouldShowAdNext(boolean persistedValue) {
        Boolean bool = (Boolean) this.showAdNextOverride.getValue();
        return bool != null ? bool.booleanValue() : persistedValue;
    }

    public final void markAdRewarded(int episodeId) {
        Object prevValue$iv;
        Object nextValue$iv;
        if (episodeId <= 0) {
            return;
        }
        MutableStateFlow<Set<Integer>> mutableStateFlow = this.rewardedEpisodes;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = SetsKt.plus((Set) prevValue$iv, Integer.valueOf(episodeId));
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        this.showAdNextOverride.setValue(Boolean.FALSE);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "Episode " + episodeId + " marked as adRewarded in memory";
        }
        BuildersKt.launch$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(episodeId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager$markAdRewarded$3, reason: invalid class name */
    /* JADX INFO: compiled from: EpisodeAdGateManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager$markAdRewarded$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeAdGateManager.kt", l = {41}, nl = {58}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager$markAdRewarded$3", v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ int $episodeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(int $episodeId, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$episodeId = $episodeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeAdGateManager.this.new AnonymousClass3(this.$episodeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager$markAdRewarded$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: EpisodeAdGateManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager$markAdRewarded$3$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "EpisodeAdGateManager.kt", l = {43, 50}, nl = {44, 51}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager$markAdRewarded$3$1", v = 2)
        @SourceDebugExtension({"SMAP\nEpisodeAdGateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeAdGateManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager$markAdRewarded$3$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,76:1\n164#2,2:77\n166#2:88\n102#2,2:89\n104#2:100\n164#2,2:101\n166#2:112\n31#3,9:79\n31#3,9:91\n31#3,9:103\n*S KotlinDebug\n*F\n+ 1 EpisodeAdGateManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager$markAdRewarded$3$1\n*L\n45#1:77,2\n45#1:88\n51#1:89,2\n51#1:100\n55#1:101,2\n55#1:112\n45#1:79,9\n51#1:91,9\n55#1:103,9\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ EpisodeAdGateManager this$0;
            private /* synthetic */ int $episodeId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(EpisodeAdGateManager $receiver, int $episodeId, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
                this.$episodeId = $episodeId;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$episodeId, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x00a6  */
            /* JADX WARN: Code duplicated, block: B:22:0x00db A[Catch: Exception -> 0x00e5, TryCatch #1 {Exception -> 0x00e5, blocks: (B:15:0x008b, B:20:0x00ad, B:22:0x00db, B:19:0x00a9), top: B:30:0x0009 }] */
            public final Object invokeSuspend(Object $result) {
                int i;
                BaseLogger this_$iv$iv;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                try {
                    try {
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                if (this.this$0.episodeRepository.markAdRewarded(this.$episodeId, (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.label = 2;
                                if (this.this$0.appSettingsRepository.setShowAdNext(false, (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                BaseLogger baseLogger = this.this$0.log;
                                i = this.$episodeId;
                                baseLogger.getTag();
                                this_$iv$iv = baseLogger;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                    String str = "✅ Persisted adRewarded=true and showAdNext=false for episodeId=" + i;
                                    break;
                                }
                                return Unit.INSTANCE;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                this.label = 2;
                                if (this.this$0.appSettingsRepository.setShowAdNext(false, (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                BaseLogger baseLogger2 = this.this$0.log;
                                i = this.$episodeId;
                                baseLogger2.getTag();
                                this_$iv$iv = baseLogger2;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                    String str2 = "✅ Persisted adRewarded=true and showAdNext=false for episodeId=" + i;
                                    break;
                                }
                                return Unit.INSTANCE;
                            case 2:
                                ResultKt.throwOnFailure($result);
                                BaseLogger baseLogger3 = this.this$0.log;
                                i = this.$episodeId;
                                baseLogger3.getTag();
                                this_$iv$iv = baseLogger3;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                    String str3 = "✅ Persisted adRewarded=true and showAdNext=false for episodeId=" + i;
                                    break;
                                }
                                return Unit.INSTANCE;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Exception e) {
                        BaseLogger baseLogger4 = this.this$0.log;
                        int i2 = this.$episodeId;
                        baseLogger4.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger4;
                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                            String str4 = "❌ Failed to persist adRewarded for episodeId=" + i2;
                        }
                    }
                } catch (Exception e2) {
                    BaseLogger baseLogger5 = this.this$0.log;
                    baseLogger5.getTag();
                    BaseLogger this_$iv$iv3 = baseLogger5;
                    this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error);
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass1(EpisodeAdGateManager.this, this.$episodeId, null), (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager$markAlternateTurnSkipped$1, reason: invalid class name */
    /* JADX INFO: compiled from: EpisodeAdGateManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager$markAlternateTurnSkipped$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "EpisodeAdGateManager.kt", l = {65}, nl = {73}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager$markAlternateTurnSkipped$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return EpisodeAdGateManager.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager$markAlternateTurnSkipped$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: EpisodeAdGateManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager$markAlternateTurnSkipped$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "EpisodeAdGateManager.kt", l = {67}, nl = {68}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager$markAlternateTurnSkipped$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nEpisodeAdGateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeAdGateManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager$markAlternateTurnSkipped$1$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,76:1\n102#2,2:77\n104#2:88\n164#2,2:89\n166#2:100\n31#3,9:79\n31#3,9:91\n*S KotlinDebug\n*F\n+ 1 EpisodeAdGateManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager$markAlternateTurnSkipped$1$1\n*L\n68#1:77,2\n68#1:88\n70#1:89,2\n70#1:100\n68#1:79,9\n70#1:91,9\n*E\n"})
        static final class C00001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ EpisodeAdGateManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00001(EpisodeAdGateManager $receiver, Continuation<? super C00001> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new C00001(this.this$0, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            this.label = 1;
                            if (this.this$0.appSettingsRepository.setShowAdNext(true, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    BaseLogger baseLogger = this.this$0.log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
                } catch (Exception e) {
                    BaseLogger baseLogger2 = this.this$0.log;
                    baseLogger2.getTag();
                    BaseLogger this_$iv$iv2 = baseLogger2;
                    this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error);
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new C00001(EpisodeAdGateManager.this, null), (Continuation) this) == coroutine_suspended) {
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

    public final void markAlternateTurnSkipped() {
        this.showAdNextOverride.setValue(Boolean.TRUE);
        BuildersKt.launch$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
