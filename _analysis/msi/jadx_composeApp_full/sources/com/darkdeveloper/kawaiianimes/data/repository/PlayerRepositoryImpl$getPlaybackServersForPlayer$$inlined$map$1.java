package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"})
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n46#2,4:112\n*E\n"})
public final class PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1 implements Flow<List<? extends ServerPlayer>> {
    private /* synthetic */ Flow $this_unsafeTransform$inlined;
    private /* synthetic */ PlayerRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1$1, reason: invalid class name */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @DebugMetadata(f = "PlayerRepositoryImpl.kt", l = {112}, nl = {115}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"collector", "$completion", "$this$unsafeTransform_u24lambda_u240"}, m = "collect", c = "com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1", v = 2)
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
            return PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1.this.collect(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Emitters.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PlayerRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n50#2:217\n87#3:218\n88#3,2:221\n90#3:224\n777#4:219\n873#4:220\n874#4:223\n1227#4:225\n*S KotlinDebug\n*F\n+ 1 PlayerRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl\n*L\n87#1:219\n87#1:220\n87#1:223\n90#1:225\n*E\n"})
    public static final class AnonymousClass2<T> implements FlowCollector {
        private /* synthetic */ FlowCollector $this_unsafeFlow;
        private /* synthetic */ PlayerRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
        @DebugMetadata(f = "PlayerRepositoryImpl.kt", l = {217}, nl = {47}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3"}, n = {"value", "$completion", "value", "$this$map_u24lambda_u240"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1$2", v = 2)
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            /* synthetic */ Object result;
            int label;
            Object L$1;
            Object L$2;
            Object L$3;
            private Object L$4;
            private int I$0;

            public AnonymousClass1(Continuation $completion) {
                super($completion);
            }

            public final Object invokeSuspend(Object $result) {
                this.result = $result;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, (Continuation) this);
            }
        }

        public AnonymousClass2(FlowCollector $receiver, PlayerRepositoryImpl playerRepositoryImpl) {
            this.$this_unsafeFlow = $receiver;
            this.this$0 = playerRepositoryImpl;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0024  */
        public final Object emit(Object value, Continuation $completion) {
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
                    FlowCollector $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                    AnonymousClass1 anonymousClass3 = anonymousClass1;
                    Iterable $this$filterTo$iv$iv = (List) value;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        ServerPlayer it = (ServerPlayer) element$iv$iv;
                        if (ServerAccessPolicy.INSTANCE.isPlaybackServerAllowed(it.getServerName(), this.this$0.sessionManager.isLoggedIn(), this.this$0.premiumEntitlement.hasValidEntitlement())) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    List listSortedWith = CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.data.repository.PlayerRepositoryImpl$getPlaybackServersForPlayer$lambda$0$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            ServerPlayer it2 = (ServerPlayer) t;
                            ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
                            Boolean boolValueOf = Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(it2.getServerName()));
                            ServerPlayer it3 = (ServerPlayer) t2;
                            ServerAccessPolicy serverAccessPolicy2 = ServerAccessPolicy.INSTANCE;
                            return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(it3.getServerName())));
                        }
                    });
                    AnonymousClass1 anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(value);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable($this$map_u24lambda_u240);
                    anonymousClass1.label = 1;
                    if ($this$map_u24lambda_u240.emit(listSortedWith, anonymousClass4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    Object obj = anonymousClass1.L$2;
                    Object obj2 = anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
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
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(collector, this.this$0);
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

    public PlayerRepositoryImpl$getPlaybackServersForPlayer$$inlined$map$1(Flow flow, PlayerRepositoryImpl playerRepositoryImpl) {
        this.$this_unsafeTransform$inlined = flow;
        this.this$0 = playerRepositoryImpl;
    }
}
