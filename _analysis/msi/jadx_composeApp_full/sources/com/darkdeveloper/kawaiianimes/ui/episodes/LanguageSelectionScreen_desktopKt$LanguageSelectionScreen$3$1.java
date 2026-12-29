package com.darkdeveloper.kawaiianimes.ui.episodes;

import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LanguageSelectionScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "LanguageSelectionScreen.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1", v = 2)
final class LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ LanguageSelectionViewModel $viewModel;
    private /* synthetic */ UserListsRepository $userLists;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1(LanguageSelectionViewModel $viewModel, UserListsRepository $userLists, Continuation<? super LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1> continuation) {
        super(2, continuation);
        this.$viewModel = $viewModel;
        this.$userLists = $userLists;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$3$1(this.$viewModel, this.$userLists, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        this.$viewModel.observeDesktopDetails(this.$userLists);
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
