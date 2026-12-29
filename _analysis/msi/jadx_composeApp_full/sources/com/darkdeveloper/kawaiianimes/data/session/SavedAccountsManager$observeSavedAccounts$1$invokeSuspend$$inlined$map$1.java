package com.darkdeveloper.kawaiianimes.data.session;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"})
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n46#2,4:112\n*E\n"})
public final class SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1 implements Flow<List<? extends SavedAccount>> {
    private /* synthetic */ Flow $this_unsafeTransform$inlined;
    private /* synthetic */ SavedAccountsManager this$0;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1$1, reason: invalid class name */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @DebugMetadata(f = "SavedAccountsManager.kt", l = {112}, nl = {115}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"collector", "$completion", "$this$unsafeTransform_u24lambda_u240"}, m = "collect", c = "com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1", v = 2)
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
            return SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1.this.collect(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Emitters.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 SavedAccountsManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$observeSavedAccounts$1\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,216:1\n50#2:217\n82#3:218\n83#3:223\n84#3:236\n1745#4:219\n1820#4,3:220\n71#5,2:224\n73#5:235\n31#6,9:226\n*S KotlinDebug\n*F\n+ 1 SavedAccountsManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$observeSavedAccounts$1\n*L\n82#1:219\n82#1:220,3\n83#1:224,2\n83#1:235\n83#1:226,9\n*E\n"})
    public static final class AnonymousClass2<T> implements FlowCollector {
        private /* synthetic */ FlowCollector $this_unsafeFlow;
        private /* synthetic */ SavedAccountsManager this$0;

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
        @DebugMetadata(f = "SavedAccountsManager.kt", l = {217}, nl = {47}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3"}, n = {"value", "$completion", "value", "$this$map_u24lambda_u240"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1$2", v = 2)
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

        public AnonymousClass2(FlowCollector $receiver, SavedAccountsManager savedAccountsManager) {
            this.$this_unsafeFlow = $receiver;
            this.this$0 = savedAccountsManager;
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
                    Iterable $this$map$iv = (List) value;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        StoredAccount it = (StoredAccount) item$iv$iv;
                        destination$iv$iv.add(SavedAccountsManager.access$toPublic(this.this$0, it));
                    }
                    List accounts = (List) destination$iv$iv;
                    BaseLogger baseLogger = this.this$0.log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str = "observeSavedAccounts emit: " + accounts.size() + " cuentas";
                    }
                    AnonymousClass1 anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(value);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable($this$map_u24lambda_u240);
                    anonymousClass1.label = 1;
                    if ($this$map_u24lambda_u240.emit(accounts, anonymousClass4) == coroutine_suspended) {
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

    public SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1(Flow flow, SavedAccountsManager savedAccountsManager) {
        this.$this_unsafeTransform$inlined = flow;
        this.this$0 = savedAccountsManager;
    }
}
