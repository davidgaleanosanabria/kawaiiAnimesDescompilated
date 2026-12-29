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
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 */
package com.darkdeveloper.kawaiianimes.data.cache;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager;
import com.darkdeveloper.kawaiianimes.data.cache.CacheSettingsObserver;
import com.darkdeveloper.kawaiianimes.data.cache.CacheSettingsObserver$1$invokeSuspend$;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cache/CacheSettingsObserver;", "", "settings", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "cache", "Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "close", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class CacheSettingsObserver {
    private final CoroutineScope scope;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public CacheSettingsObserver(AppSettingsRepository settings, AppCacheManager cache) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)settings, (String)"settings");
        Intrinsics.checkNotNullParameter((Object)cache, (String)"cache");
        this.scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null).plus((CoroutineContext)Dispatchers.getDefault()));
        BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((AppSettingsRepository)var1_1, (AppCacheManager)var2_2, null){
            private int label;
            private /* synthetic */ AppSettingsRepository $settings;
            private /* synthetic */ AppCacheManager $cache;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$settings = var1_1;
                this.$cache = var2_2;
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
                        void var1_1;
                        ResultKt.throwOnFailure((Object)$result);
                        Flow<AppSettings> $this$unsafeTransform$iv$iv = this.$settings.observeSettings();
                        this.label = 1;
                        if (FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<Integer>((Flow)var1_1){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof 1$invokeSuspend$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ 1$invokeSuspend$$inlined$map$1 this$0;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        {
                                            void var2_2;
                                            void var1_1;
                                            this.this$0 = var1_1;
                                            super((Continuation)var2_2);
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        public final Object invokeSuspend(Object $result) {
                                            void var1_1;
                                            this.result = var1_1;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.collect(null, (Continuation)this);
                                        }
                                    };
                                }
                                $result /* !! */  = $continuation.result;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                        $result /* !! */  = $continuation;
                                        $this$unsafeTransform_u24lambda_u240 = collector;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240){
                                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                                            {
                                                void var1_1;
                                                this.$this_unsafeFlow = var1_1;
                                            }

                                            /*
                                             * Unable to fully structure code
                                             * Could not resolve type clashes
                                             */
                                            public final Object emit(Object value, Continuation $completion) {
                                                if (!($completion instanceof 1$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                                var3_3 = $completion;
                                                if ((var3_3.label & -2147483648) != 0) {
                                                    var3_3.label -= -2147483648;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    $continuation = new ContinuationImpl(this, $completion){
                                                        Object L$0;
                                                        /* synthetic */ Object result;
                                                        int label;
                                                        Object L$1;
                                                        Object L$2;
                                                        Object L$3;
                                                        private Object L$4;
                                                        private int I$0;
                                                        private /* synthetic */ 1$invokeSuspend$$inlined$map$1$2 this$0;
                                                        {
                                                            void var2_2;
                                                            void var1_1;
                                                            this.this$0 = var1_1;
                                                            super((Continuation)var2_2);
                                                        }

                                                        /*
                                                         * WARNING - void declaration
                                                         */
                                                        public final Object invokeSuspend(Object $result) {
                                                            void var1_1;
                                                            this.result = var1_1;
                                                            this.label |= Integer.MIN_VALUE;
                                                            return this.this$0.emit(null, (Continuation)this);
                                                        }
                                                    };
                                                }
                                                $result /* !! */  = $continuation.result;
                                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch ($continuation.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                        $result /* !! */  = $continuation;
                                                        var5_5 = value;
                                                        var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                                        (Continuation)$continuation;
                                                        var8_8 = (AppSettings)value;
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)Boxing.boxInt((int)var8_8.getTotalCacheSizeMb()), (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl36
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl36:
                                                        // 2 sources

                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                        }, (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl29
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$2;
                                        $continuation.L$1;
                                        (FlowCollector)var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        })).collect(new FlowCollector(this.$cache){
                            private /* synthetic */ AppCacheManager $cache;
                            {
                                void var1_1;
                                this.$cache = var1_1;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object emit(int it, Continuation<? super Unit> $completion) {
                                if (!($completion instanceof emit.1)) ** GOTO lbl-1000
                                var3_6 = $completion;
                                if ((var3_6.label & -2147483648) != 0) {
                                    var3_6.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        int I$0;
                                        /* synthetic */ Object result;
                                        private /* synthetic */ 2<T> this$0;
                                        int label;
                                        {
                                            void var2_2;
                                            void var1_1;
                                            this.this$0 = var1_1;
                                            super((Continuation)var2_2);
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        public final Object invokeSuspend(Object $result) {
                                            void var1_1;
                                            this.result = var1_1;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.emit(0, (Continuation<Unit>)((Continuation)this));
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var4_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        $continuation.I$0 = it;
                                        $continuation.label = 1;
                                        if (this.$cache.setTotalLimit(it, (Continuation<? super Unit>)$continuation) == var4_7) {
                                            return var4_7;
                                        }
                                    }
                                    case 1: {
                                        var3_6.I$0;
                                        try {
                                            ResultKt.throwOnFailure((Object)$result);
                                        }
                                        catch (CancellationException v0) {
                                            it = v0;
                                            throw v0;
                                        }
                                        catch (Exception e) {
                                            $result = Logger.Companion.withTag("AppCache");
                                            (Throwable)e;
                                            $this$iv.getTag();
                                            e = (BaseLogger)$this$iv;
                                            severity$iv$iv = Severity.Error;
                                            var1_4.getConfig().getMinSeverity().compareTo((Enum)var2_5);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }, (Continuation)this) != object) return Unit.INSTANCE;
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

    public final void close() {
        CoroutineScopeKt.cancel$default((CoroutineScope)this.scope, null, (int)1, null);
    }
}

