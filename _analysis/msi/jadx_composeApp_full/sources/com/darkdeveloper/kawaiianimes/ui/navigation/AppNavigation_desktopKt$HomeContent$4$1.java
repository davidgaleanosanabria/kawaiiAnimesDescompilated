package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRefreshBus;
import com.darkdeveloper.kawaiianimes.ui.home.RefreshOutcome;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppNavigation.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigation_desktopKt$HomeContent$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AppNavigation.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation_desktopKt$HomeContent$4$1", v = 2)
@SourceDebugExtension({"SMAP\nAppNavigation.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigation.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigation_desktopKt$HomeContent$4$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,436:1\n1#2:437\n*E\n"})
final class AppNavigation_desktopKt$HomeContent$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ HomeRefreshBus $refreshBus;
    private /* synthetic */ State<RefreshOutcome> $refreshOutcome$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigation_desktopKt$HomeContent$4$1(HomeRefreshBus $refreshBus, State<RefreshOutcome> state, Continuation<? super AppNavigation_desktopKt$HomeContent$4$1> continuation) {
        super(2, continuation);
        this.$refreshBus = $refreshBus;
        this.$refreshOutcome$delegate = state;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AppNavigation_desktopKt$HomeContent$4$1(this.$refreshBus, this.$refreshOutcome$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        RefreshOutcome p0 = AppNavigation_desktopKt.HomeContent$lambda$6(this.$refreshOutcome$delegate);
        if (p0 != null) {
            this.$refreshBus.finish$KawaiiAnimesKMP_composeApp(p0);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
