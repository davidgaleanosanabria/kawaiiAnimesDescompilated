/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.NonCancellable
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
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
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0018\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager;", "", "episodeRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "appSettingsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;)V", "log", "Lco/touchlab/kermit/Logger;", "rewardedEpisodes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "showAdNextOverride", "", "isAdRewarded", "episodeId", "shouldShowAdNext", "persistedValue", "markAdRewarded", "", "markAlternateTurnSkipped", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nEpisodeAdGateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeAdGateManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,76:1\n230#2,5:77\n71#3,2:82\n73#3:93\n31#4,9:84\n*S KotlinDebug\n*F\n+ 1 EpisodeAdGateManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager\n*L\n35#1:77,5\n38#1:82,2\n38#1:93\n38#1:84,9\n*E\n"})
public final class EpisodeAdGateManager {
    private final EpisodeRepository episodeRepository;
    private final AppSettingsRepository appSettingsRepository;
    private final ApplicationScope applicationScope;
    private final Logger log;
    private final MutableStateFlow<Set<Integer>> rewardedEpisodes;
    private final MutableStateFlow<Boolean> showAdNextOverride;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeAdGateManager(EpisodeRepository episodeRepository, AppSettingsRepository appSettingsRepository, ApplicationScope applicationScope) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)episodeRepository, (String)"episodeRepository");
        Intrinsics.checkNotNullParameter((Object)appSettingsRepository, (String)"appSettingsRepository");
        Intrinsics.checkNotNullParameter((Object)applicationScope, (String)"applicationScope");
        this.episodeRepository = var1_1;
        this.appSettingsRepository = var2_2;
        this.applicationScope = var3_3;
        this.log = Logger.Companion.withTag("EpisodeAdGateManager");
        this.rewardedEpisodes = StateFlowKt.MutableStateFlow((Object)SetsKt.emptySet());
        this.showAdNextOverride = StateFlowKt.MutableStateFlow(null);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isAdRewarded(int episodeId) {
        void var1_1;
        return episodeId > 0 && ((Set)this.rewardedEpisodes.getValue()).contains((int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean shouldShowAdNext(boolean persistedValue) {
        void var1_1;
        Boolean bl = (Boolean)this.showAdNextOverride.getValue();
        if (bl != null) {
            return bl;
        }
        return (boolean)var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final void markAdRewarded(int episodeId) {
        void var1_1;
        void var3_3;
        void var2_2;
        Set set;
        Set nextValue$iv;
        Object prevValue$iv;
        if (episodeId <= 0) {
            return;
        }
        MutableStateFlow<Set<Integer>> $this$update$iv = this.rewardedEpisodes;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = SetsKt.plus((Set)(set = (Set)prevValue$iv), (Object)episodeId)))) {
        }
        this.showAdNextOverride.setValue((Object)Boolean.FALSE);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
            String cfr_ignored_0 = "Episode " + episodeId + " marked as adRewarded in memory";
        }
        BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ EpisodeAdGateManager this$0;
            private /* synthetic */ int $episodeId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$episodeId = var2_2;
                super(2, (Continuation)var3_3);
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
                        this.label = 1;
                        if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)NonCancellable.INSTANCE), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$episodeId, null){
                            private int label;
                            private /* synthetic */ EpisodeAdGateManager this$0;
                            private /* synthetic */ int $episodeId;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$episodeId = var2_2;
                                super(2, (Continuation)var3_3);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                var4_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.label = 1;
                                        if (EpisodeAdGateManager.access$getEpisodeRepository$p(this.this$0).markAdRewarded(this.$episodeId, (Continuation<? super Unit>)((Continuation)this)) == var4_6) {
                                            return var4_6;
                                        }
                                    }
                                    case 1: {
                                        try {
                                            ResultKt.throwOnFailure((Object)$result);
                                        }
                                        catch (Exception e) {
                                            var2_7 = EpisodeAdGateManager.access$getLog$p(this.this$0);
                                            (Throwable)e;
                                            e = this.$episodeId;
                                            $this$iv.getTag();
                                            var3_9 = (BaseLogger)$this$iv;
                                            severity$iv$iv = Severity.Error;
                                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) ** GOTO lbl27
                                            "\u274c Failed to persist adRewarded for episodeId=" + e;
                                        }
lbl27:
                                        // 5 sources

                                        this.label = 2;
                                        if (EpisodeAdGateManager.access$getAppSettingsRepository$p(this.this$0).setShowAdNext(false, (Continuation<? super Unit>)((Continuation)this)) == var4_6) {
                                            return var4_6;
                                        }
                                        ** GOTO lbl34
                                    }
                                    case 2: {
                                        try {
                                            ResultKt.throwOnFailure((Object)e);
lbl34:
                                            // 2 sources

                                            e = EpisodeAdGateManager.access$getLog$p(this.this$0);
                                            severity$iv$iv = this.$episodeId;
                                            $this$iv.getTag();
                                            $this$iv = $this$iv;
                                            severity$iv$iv = Severity.Info;
                                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                                "\u2705 Persisted adRewarded=true and showAdNext=false for episodeId=" + severity$iv$iv;
                                            }
                                        }
                                        catch (Exception e) {
                                            severity$iv$iv = EpisodeAdGateManager.access$getLog$p(this.this$0);
                                            (Throwable)e;
                                            $this$iv.getTag();
                                            e = (BaseLogger)var2_7;
                                            severity$iv$iv = Severity.Error;
                                            var1_5.getConfig().getMinSeverity().compareTo((Enum)var3_9);
                                        }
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
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
        }), (int)3, null);
    }

    public final void markAlternateTurnSkipped() {
        this.showAdNextOverride.setValue((Object)Boolean.TRUE);
        BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ EpisodeAdGateManager this$0;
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
                        this.label = 1;
                        if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)NonCancellable.INSTANCE), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ EpisodeAdGateManager this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                var2_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.label = 1;
                                        if (EpisodeAdGateManager.access$getAppSettingsRepository$p(this.this$0).setShowAdNext(true, (Continuation<? super Unit>)((Continuation)this)) == var2_4) {
                                            return var2_4;
                                        }
                                        ** GOTO lbl13
                                    }
                                    case 1: {
                                        try {
                                            ResultKt.throwOnFailure((Object)$result);
lbl13:
                                            // 2 sources

                                            $this$iv = EpisodeAdGateManager.access$getLog$p(this.this$0);
                                            $this$iv.getTag();
                                            $this$iv = (BaseLogger)$this$iv;
                                            severity$iv$iv = Severity.Info;
                                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                        }
                                        catch (Exception e) {
                                            severity$iv$iv = EpisodeAdGateManager.access$getLog$p(this.this$0);
                                            (Throwable)e;
                                            $this$iv.getTag();
                                            $this$iv = $this$iv;
                                            severity$iv$iv = Severity.Error;
                                            var2_4.getConfig().getMinSeverity().compareTo((Enum)var1_3);
                                        }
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
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
        }), (int)3, null);
    }

    public static final /* synthetic */ EpisodeRepository access$getEpisodeRepository$p(EpisodeAdGateManager $this) {
        return $this.episodeRepository;
    }

    public static final /* synthetic */ Logger access$getLog$p(EpisodeAdGateManager $this) {
        return $this.log;
    }

    public static final /* synthetic */ AppSettingsRepository access$getAppSettingsRepository$p(EpisodeAdGateManager $this) {
        return $this.appSettingsRepository;
    }
}

