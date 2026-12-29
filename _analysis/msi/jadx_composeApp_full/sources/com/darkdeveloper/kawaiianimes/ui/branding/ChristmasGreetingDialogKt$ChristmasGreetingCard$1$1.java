package com.darkdeveloper.kawaiianimes.ui.branding;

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

/* JADX INFO: compiled from: ChristmasGreetingDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingDialogKt$ChristmasGreetingCard$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ChristmasGreetingDialog.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt$ChristmasGreetingCard$1$1", v = 2)
@SourceDebugExtension({"SMAP\nChristmasGreetingDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasGreetingDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingDialogKt$ChristmasGreetingCard$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
final class ChristmasGreetingDialogKt$ChristmasGreetingCard$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ FocusRequester $closeFocusRequester;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChristmasGreetingDialogKt$ChristmasGreetingCard$1$1(FocusRequester $closeFocusRequester, Continuation<? super ChristmasGreetingDialogKt$ChristmasGreetingCard$1$1> continuation) {
        super(2, continuation);
        this.$closeFocusRequester = $closeFocusRequester;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> christmasGreetingDialogKt$ChristmasGreetingCard$1$1 = new ChristmasGreetingDialogKt$ChristmasGreetingCard$1$1(this.$closeFocusRequester, continuation);
        christmasGreetingDialogKt$ChristmasGreetingCard$1$1.L$0 = value;
        return christmasGreetingDialogKt$ChristmasGreetingCard$1$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        FocusRequester focusRequester = this.$closeFocusRequester;
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boxing.boxBoolean(FocusRequester.requestFocus-3ESFkO8$default(focusRequester, 0, 1, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
