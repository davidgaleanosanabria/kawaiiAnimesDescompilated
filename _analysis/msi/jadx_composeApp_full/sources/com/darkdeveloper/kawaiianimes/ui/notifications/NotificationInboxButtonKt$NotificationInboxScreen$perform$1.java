package com.darkdeveloper.kawaiianimes.ui.notifications;

import androidx.compose.runtime.MutableState;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NotificationInboxButton.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt$NotificationInboxScreen$perform$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "NotificationInboxButton.kt", l = {121}, nl = {122}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButtonKt$NotificationInboxScreen$perform$1", v = 2)
final class NotificationInboxButtonKt$NotificationInboxScreen$perform$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
    private /* synthetic */ MutableState<String> $error$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationInboxButtonKt$NotificationInboxScreen$perform$1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, MutableState<String> mutableState, Continuation<? super NotificationInboxButtonKt$NotificationInboxScreen$perform$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$error$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new NotificationInboxButtonKt$NotificationInboxScreen$perform$1(this.$action, this.$error$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = this.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function1<Continuation<? super Unit>, Object> function1 = this.$action;
                    this.label = 1;
                    if (function1.invoke(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0 = this.$error$delegate;
            r0.setValue(null);
        } catch (CancellationException e) {
            throw r0;
        } catch (Exception unused) {
            this.$error$delegate.setValue("No se pudo actualizar la bandeja. Intenta de nuevo.");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
