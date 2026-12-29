package com.darkdeveloper.kawaiianimes.ui.navigation;

import com.darkdeveloper.kawaiianimes.ui.home.HomeRefreshBus;
import com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: AppNavigation.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigation_desktopKt$HomeContent$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AppNavigation.desktop.kt", l = {136}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation_desktopKt$HomeContent$2$1", v = 2)
final class AppNavigation_desktopKt$HomeContent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ HomeRefreshBus $refreshBus;
    private /* synthetic */ HomeViewModel $homeViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigation_desktopKt$HomeContent$2$1(HomeRefreshBus $refreshBus, HomeViewModel $homeViewModel, Continuation<? super AppNavigation_desktopKt$HomeContent$2$1> continuation) {
        super(2, continuation);
        this.$refreshBus = $refreshBus;
        this.$homeViewModel = $homeViewModel;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AppNavigation_desktopKt$HomeContent$2$1(this.$refreshBus, this.$homeViewModel, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SharedFlow<Unit> requests = this.$refreshBus.getRequests();
                final HomeViewModel homeViewModel = this.$homeViewModel;
                this.label = 1;
                if (requests.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation_desktopKt$HomeContent$2$1.1
                    private Object emit$1a2cb25a$74a0108b() {
                        homeViewModel.refresh();
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        homeViewModel.refresh();
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
