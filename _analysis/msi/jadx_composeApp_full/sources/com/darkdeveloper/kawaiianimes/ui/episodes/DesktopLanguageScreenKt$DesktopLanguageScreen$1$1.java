package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopLanguageScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/DesktopLanguageScreenKt$DesktopLanguageScreen$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopLanguageScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreenKt$DesktopLanguageScreen$1$1", v = 2)
final class DesktopLanguageScreenKt$DesktopLanguageScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ List<AnimeLanguage> $languages;
    private /* synthetic */ LanguageSelectionViewModel.LanguageUiState $state;
    private /* synthetic */ MutableState<Boolean> $appliedPreferredFocus$delegate;
    private /* synthetic */ MutableIntState $focusedIndex$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DesktopLanguageScreenKt$DesktopLanguageScreen$1$1(List<? extends AnimeLanguage> list, LanguageSelectionViewModel.LanguageUiState $state, MutableState<Boolean> mutableState, MutableIntState $focusedIndex$delegate, Continuation<? super DesktopLanguageScreenKt$DesktopLanguageScreen$1$1> continuation) {
        super(2, continuation);
        this.$languages = list;
        this.$state = $state;
        this.$appliedPreferredFocus$delegate = mutableState;
        this.$focusedIndex$delegate = $focusedIndex$delegate;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopLanguageScreenKt$DesktopLanguageScreen$1$1(this.$languages, this.$state, this.$appliedPreferredFocus$delegate, this.$focusedIndex$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        int idx;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (!((Boolean) ((State) this.$appliedPreferredFocus$delegate).getValue()).booleanValue()) {
            if ((!this.$languages.isEmpty()) && this.$state.getPreferredLanguage() != null && (idx = this.$languages.indexOf(this.$state.getPreferredLanguage())) >= 0) {
                this.$focusedIndex$delegate.setIntValue(idx);
                this.$appliedPreferredFocus$delegate.setValue(true);
            }
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
