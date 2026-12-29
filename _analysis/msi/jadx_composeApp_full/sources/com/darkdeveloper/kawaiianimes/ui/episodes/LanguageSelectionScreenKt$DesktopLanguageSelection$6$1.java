package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LanguageSelectionScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreenKt$DesktopLanguageSelection$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "LanguageSelectionScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionScreenKt$DesktopLanguageSelection$6$1", v = 2)
final class LanguageSelectionScreenKt$DesktopLanguageSelection$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ LanguageSelectionViewModel.LanguageUiState $state;
    private /* synthetic */ Function1<AnimeLanguage, Unit> $onLanguageSelected;
    private /* synthetic */ MutableState<AnimeLanguage> $pendingLanguage$delegate;
    private /* synthetic */ MutableState<Boolean> $showBlockDialog$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LanguageSelectionScreenKt$DesktopLanguageSelection$6$1(LanguageSelectionViewModel.LanguageUiState $state, Function1<? super AnimeLanguage, Unit> function1, MutableState<AnimeLanguage> mutableState, MutableState<Boolean> mutableState2, Continuation<? super LanguageSelectionScreenKt$DesktopLanguageSelection$6$1> continuation) {
        super(2, continuation);
        this.$state = $state;
        this.$onLanguageSelected = function1;
        this.$pendingLanguage$delegate = mutableState;
        this.$showBlockDialog$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new LanguageSelectionScreenKt$DesktopLanguageSelection$6$1(this.$state, this.$onLanguageSelected, this.$pendingLanguage$delegate, this.$showBlockDialog$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$state.getCanPlayWithoutPoints() && LanguageSelectionScreenKt.access$DesktopLanguageSelection$lambda$5(this.$pendingLanguage$delegate) != null) {
            LanguageSelectionScreenKt.DesktopLanguageSelection$lambda$3(this.$showBlockDialog$delegate, false);
            Function1<AnimeLanguage, Unit> function1 = this.$onLanguageSelected;
            AnimeLanguage animeLanguageAccess$DesktopLanguageSelection$lambda$5 = LanguageSelectionScreenKt.access$DesktopLanguageSelection$lambda$5(this.$pendingLanguage$delegate);
            Intrinsics.checkNotNull(animeLanguageAccess$DesktopLanguageSelection$lambda$5);
            function1.invoke(animeLanguageAccess$DesktopLanguageSelection$lambda$5);
            this.$pendingLanguage$delegate.setValue(null);
        } else if (LanguageSelectionScreenKt.access$DesktopLanguageSelection$lambda$5(this.$pendingLanguage$delegate) != null) {
            LanguageSelectionScreenKt.DesktopLanguageSelection$lambda$3(this.$showBlockDialog$delegate, this.$state.getCanSpendPoints());
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
