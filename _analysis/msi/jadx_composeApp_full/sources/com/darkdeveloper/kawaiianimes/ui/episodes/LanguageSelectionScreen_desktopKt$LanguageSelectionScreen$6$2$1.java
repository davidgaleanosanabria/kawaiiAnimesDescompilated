package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel.C03921;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: LanguageSelectionScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1 extends FunctionReferenceImpl implements Function1<AnimeLanguage, Unit> {
    LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$6$2$1(LanguageSelectionViewModel languageSelectionViewModel) {
        super(1, languageSelectionViewModel, LanguageSelectionViewModel.class, "onDownload", "onDownload(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;)V", 0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        AnimeLanguage animeLanguage = (AnimeLanguage) p1;
        Intrinsics.checkNotNullParameter(animeLanguage, "p0");
        LanguageSelectionViewModel languageSelectionViewModel = (LanguageSelectionViewModel) ((CallableReference) this).receiver;
        Intrinsics.checkNotNullParameter(animeLanguage, "language");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(languageSelectionViewModel), (CoroutineContext) null, (CoroutineStart) null, languageSelectionViewModel.new C03921(animeLanguage, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private void invoke(AnimeLanguage p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LanguageSelectionViewModel languageSelectionViewModel = (LanguageSelectionViewModel) ((CallableReference) this).receiver;
        Intrinsics.checkNotNullParameter(p0, "language");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(languageSelectionViewModel), (CoroutineContext) null, (CoroutineStart) null, languageSelectionViewModel.new C03921(p0, null), 3, (Object) null);
    }
}
