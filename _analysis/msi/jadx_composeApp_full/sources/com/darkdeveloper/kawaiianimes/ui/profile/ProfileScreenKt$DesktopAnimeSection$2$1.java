package com.darkdeveloper.kawaiianimes.ui.profile;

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

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileScreenKt$DesktopAnimeSection$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ProfileScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreenKt$DesktopAnimeSection$2$1", v = 2)
final class ProfileScreenKt$DesktopAnimeSection$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $activateInitially;
    private /* synthetic */ Function1<Function1<? super Integer, Unit>, Unit> $onActivate;
    private /* synthetic */ Function1<Integer, Unit> $scrollByPage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ProfileScreenKt$DesktopAnimeSection$2$1(boolean $activateInitially, Function1<? super Function1<? super Integer, Unit>, Unit> function1, Function1<? super Integer, Unit> function2, Continuation<? super ProfileScreenKt$DesktopAnimeSection$2$1> continuation) {
        super(2, continuation);
        this.$activateInitially = $activateInitially;
        this.$onActivate = function1;
        this.$scrollByPage = function2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ProfileScreenKt$DesktopAnimeSection$2$1(this.$activateInitially, this.$onActivate, this.$scrollByPage, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$activateInitially) {
            this.$onActivate.invoke(this.$scrollByPage);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
