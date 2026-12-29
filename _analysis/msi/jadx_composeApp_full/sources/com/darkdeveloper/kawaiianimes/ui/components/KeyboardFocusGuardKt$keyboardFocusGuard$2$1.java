package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: KeyboardFocusGuard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/KeyboardFocusGuardKt$keyboardFocusGuard$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "KeyboardFocusGuard.kt", l = {47}, nl = {48}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"$this$LaunchedEffect", "attempts"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt$keyboardFocusGuard$2$1", v = 2)
@SourceDebugExtension({"SMAP\nKeyboardFocusGuard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardFocusGuard.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KeyboardFocusGuardKt$keyboardFocusGuard$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
final class KeyboardFocusGuardKt$keyboardFocusGuard$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ boolean $enabled;
    private /* synthetic */ MutableState<Boolean> $hasFocus$delegate;
    private /* synthetic */ FocusRequester $requester;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KeyboardFocusGuardKt$keyboardFocusGuard$2$1(boolean $enabled, MutableState<Boolean> mutableState, FocusRequester $requester, Continuation<? super KeyboardFocusGuardKt$keyboardFocusGuard$2$1> continuation) {
        super(2, continuation);
        this.$enabled = $enabled;
        this.$hasFocus$delegate = mutableState;
        this.$requester = $requester;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> keyboardFocusGuardKt$keyboardFocusGuard$2$1 = new KeyboardFocusGuardKt$keyboardFocusGuard$2$1(this.$enabled, this.$hasFocus$delegate, this.$requester, continuation);
        keyboardFocusGuardKt$keyboardFocusGuard$2$1.L$0 = value;
        return keyboardFocusGuardKt$keyboardFocusGuard$2$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        int attempts;
        CoroutineScope $this$LaunchedEffect = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                attempts = 0;
                break;
            case 1:
                int attempts2 = this.I$0;
                ResultKt.throwOnFailure($result);
                attempts = attempts2 + 1;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (this.$enabled && !KeyboardFocusGuardKt.keyboardFocusGuard$lambda$2(this.$hasFocus$delegate) && attempts < 40) {
            FocusRequester focusRequester = this.$requester;
            try {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(Boxing.boxBoolean(FocusRequester.requestFocus-3ESFkO8$default(focusRequester, 0, 1, (Object) null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            this.L$0 = $this$LaunchedEffect;
            this.I$0 = attempts;
            this.label = 1;
            if (DelayKt.delay(50L, (Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            attempts++;
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
