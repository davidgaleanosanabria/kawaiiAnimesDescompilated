package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchAnimes$$inlined$map$2.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"})
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n46#2,4:112\n*E\n"})
public final class AnimeRepositoryImpl$searchAnimes$$inlined$map$2 implements Flow<List<? extends Anime>> {
    private /* synthetic */ Flow $this_unsafeTransform$inlined;
    private /* synthetic */ String $query$inlined;
    private /* synthetic */ AnimeRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchAnimes$$inlined$map$2$1, reason: invalid class name */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchAnimes$$inlined$map$2$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {112}, nl = {115}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"collector", "$completion", "$this$unsafeTransform_u24lambda_u240"}, m = "collect", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchAnimes$$inlined$map$2", v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;
        Object L$0;
        Object L$1;
        Object L$2;

        public AnonymousClass1(Continuation $completion) {
            super($completion);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AnimeRepositoryImpl$searchAnimes$$inlined$map$2.this.collect(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchAnimes$$inlined$map$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: Emitters.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchAnimes$$inlined$map$2$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnimeRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl\n*L\n1#1,216:1\n50#2:217\n83#3:218\n96#3:219\n*E\n"})
    public static final class AnonymousClass2<T> implements FlowCollector {
        private /* synthetic */ FlowCollector $this_unsafeFlow;
        private /* synthetic */ String $query$inlined;
        private /* synthetic */ AnimeRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchAnimes$$inlined$map$2$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AnimeRepositoryImpl$searchAnimes$$inlined$map$2$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
        @DebugMetadata(f = "AnimeRepositoryImpl.kt", l = {218, 217}, nl = {219, 47}, i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3"}, n = {"value", "$completion", "value", "$this$map_u24lambda_u240", "$completion", "rows", "value", "$completion", "value", "$this$map_u24lambda_u240"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.data.repository.AnimeRepositoryImpl$searchAnimes$$inlined$map$2$2", v = 2)
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            /* synthetic */ Object result;
            int label;
            Object L$1;
            Object L$2;
            Object L$3;
            FlowCollector L$4$5f790d9c;
            private int I$0;
            Object L$5;
            Object L$6;

            public AnonymousClass1(Continuation $completion) {
                super($completion);
            }

            public final Object invokeSuspend(Object $result) {
                this.result = $result;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, (Continuation) this);
            }
        }

        public AnonymousClass2(FlowCollector $receiver, String str, AnimeRepositoryImpl animeRepositoryImpl) {
            this.$this_unsafeFlow = $receiver;
            this.$query$inlined = str;
            this.this$0 = animeRepositoryImpl;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x015e  */
        /* JADX WARN: Code duplicated, block: B:7:0x0024  */
        public final Object emit(Object value, Continuation $completion) {
            AnonymousClass1 anonymousClass1;
            FlowCollector flowCollector;
            FlowCollector $this$map_u24lambda_u240;
            Object value2;
            AnonymousClass1 anonymousClass2;
            Object objWithContext;
            AnonymousClass1 anonymousClass3;
            if ($completion instanceof AnonymousClass1) {
                AnonymousClass1 anonymousClass4 = (AnonymousClass1) $completion;
                anonymousClass1 = anonymousClass4;
                if ((anonymousClass4.label & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label -= Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1($completion);
                }
            } else {
                anonymousClass1 = new AnonymousClass1($completion);
            }
            Object $result = anonymousClass1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    FlowCollector flowCollector2 = this.$this_unsafeFlow;
                    anonymousClass2 = anonymousClass1;
                    value2 = value;
                    $this$map_u24lambda_u240 = flowCollector2;
                    flowCollector = flowCollector2;
                    List rows = (List) value2;
                    CoroutineContext io = Dispatchers.getIO();
                    AnimeRepositoryImpl$searchAnimes$2$1 animeRepositoryImpl$searchAnimes$2$1 = new AnimeRepositoryImpl$searchAnimes$2$1(this.$query$inlined, rows, this.this$0, null);
                    AnonymousClass1 anonymousClass5 = anonymousClass1;
                    anonymousClass5.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(value2);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable($this$map_u24lambda_u240);
                    anonymousClass1.L$4$5f790d9c = flowCollector;
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable((Continuation) anonymousClass1);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(rows);
                    anonymousClass1.label = 1;
                    objWithContext = BuildersKt.withContext(io, animeRepositoryImpl$searchAnimes$2$1, anonymousClass5);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(value2);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable($this$map_u24lambda_u240);
                    anonymousClass1.L$4$5f790d9c = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(objWithContext, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    flowCollector = anonymousClass1.L$4$5f790d9c;
                    $this$map_u24lambda_u240 = (FlowCollector) anonymousClass1.L$3;
                    value2 = anonymousClass1.L$2;
                    anonymousClass2 = (AnonymousClass1) anonymousClass1.L$1;
                    value = anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(value2);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable($this$map_u24lambda_u240);
                    anonymousClass1.L$4$5f790d9c = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(objWithContext, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    Object obj = anonymousClass1.L$2;
                    Object obj2 = anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object collect(FlowCollector collector, Continuation $completion) {
        AnonymousClass1 anonymousClass1;
        if ($completion instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) $completion;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1($completion);
            }
        } else {
            anonymousClass1 = new AnonymousClass1($completion);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow flow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(collector, this.$query$inlined, this.this$0);
                AnonymousClass1 anonymousClass4 = anonymousClass1;
                anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(collector);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(collector);
                anonymousClass1.label = 1;
                if (flow.collect(anonymousClass3, anonymousClass4) == coroutine_suspended) {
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

    public AnimeRepositoryImpl$searchAnimes$$inlined$map$2(Flow flow, String str, AnimeRepositoryImpl animeRepositoryImpl) {
        this.$this_unsafeTransform$inlined = flow;
        this.$query$inlined = str;
        this.this$0 = animeRepositoryImpl;
    }
}
