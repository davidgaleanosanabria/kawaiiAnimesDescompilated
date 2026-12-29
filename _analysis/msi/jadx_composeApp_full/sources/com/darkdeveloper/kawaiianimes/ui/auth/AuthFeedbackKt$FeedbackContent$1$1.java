package com.darkdeveloper.kawaiianimes.ui.auth;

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

/* JADX INFO: compiled from: AuthFeedback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthFeedbackKt$FeedbackContent$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AuthFeedback.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackKt$FeedbackContent$1$1", v = 2)
@SourceDebugExtension({"SMAP\nAuthFeedback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedbackKt$FeedbackContent$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
final class AuthFeedbackKt$FeedbackContent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ AuthAction $action;
    private /* synthetic */ FocusRequester $focus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthFeedbackKt$FeedbackContent$1$1(AuthAction $action, FocusRequester $focus, Continuation<? super AuthFeedbackKt$FeedbackContent$1$1> continuation) {
        super(2, continuation);
        this.$action = $action;
        this.$focus = $focus;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> authFeedbackKt$FeedbackContent$1$1 = new AuthFeedbackKt$FeedbackContent$1$1(this.$action, this.$focus, continuation);
        authFeedbackKt$FeedbackContent$1$1.L$0 = value;
        return authFeedbackKt$FeedbackContent$1$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$action != null) {
            FocusRequester focusRequester = this.$focus;
            try {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(Boxing.boxBoolean(FocusRequester.requestFocus-3ESFkO8$default(focusRequester, 0, 1, (Object) null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
