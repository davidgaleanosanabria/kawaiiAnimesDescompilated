package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChristmasGreetingDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingDialogKt$ChristmasGreetingHost$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ChristmasGreetingDialog.kt", l = {150}, nl = {151}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt$ChristmasGreetingHost$2$1", v = 2)
final class ChristmasGreetingDialogKt$ChristmasGreetingHost$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ AppSettingsRepository $settingsRepository;
    private /* synthetic */ ChristmasGreeting $greeting;
    private /* synthetic */ MutableState<Boolean> $visible$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChristmasGreetingDialogKt$ChristmasGreetingHost$2$1(AppSettingsRepository $settingsRepository, ChristmasGreeting $greeting, MutableState<Boolean> mutableState, Continuation<? super ChristmasGreetingDialogKt$ChristmasGreetingHost$2$1> continuation) {
        super(2, continuation);
        this.$settingsRepository = $settingsRepository;
        this.$greeting = $greeting;
        this.$visible$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ChristmasGreetingDialogKt$ChristmasGreetingHost$2$1(this.$settingsRepository, this.$greeting, this.$visible$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object seenChristmasGreetingKey;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                seenChristmasGreetingKey = this.$settingsRepository.getSeenChristmasGreetingKey((Continuation) this);
                if (seenChristmasGreetingKey == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                seenChristmasGreetingKey = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!Intrinsics.areEqual(seenChristmasGreetingKey, this.$greeting.getStorageKey())) {
            ChristmasGreetingDialogKt.ChristmasGreetingHost$lambda$8(this.$visible$delegate, true);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
