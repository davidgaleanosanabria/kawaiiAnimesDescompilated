package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationKt$AppNavigation$5$2$1$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "message", ""})
@DebugMetadata(f = "AppNavigation.kt", l = {288}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"message"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt$AppNavigation$5$2$1$5$1", v = 2)
final class AppNavigationKt$AppNavigation$5$2$1$5$1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ SnackbarHostState $snackbarHostState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigationKt$AppNavigation$5$2$1$5$1(SnackbarHostState $snackbarHostState, Continuation<? super AppNavigationKt$AppNavigation$5$2$1$5$1> continuation) {
        super(2, continuation);
        this.$snackbarHostState = $snackbarHostState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> appNavigationKt$AppNavigation$5$2$1$5$1 = new AppNavigationKt$AppNavigation$5$2$1$5$1(this.$snackbarHostState, continuation);
        appNavigationKt$AppNavigation$5$2$1$5$1.L$0 = value;
        return appNavigationKt$AppNavigation$5$2$1$5$1;
    }

    private Object invoke(String p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        String message = (String) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.L$0 = SpillingKt.nullOutSpilledVariable(message);
                this.label = 1;
                if (SnackbarHostState.showSnackbar$default(this.$snackbarHostState, message, (String) null, false, (SnackbarDuration) null, (Continuation) this, 14, (Object) null) == coroutine_suspended) {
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

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((String) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
