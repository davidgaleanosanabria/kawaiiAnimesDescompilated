package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel.C04661;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsScreenKt$SharedSettingsScreen$3$2$3$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SettingsScreenKt$SharedSettingsScreen$3$2$3$2$1 extends FunctionReferenceImpl implements Function1<EpisodeAdFrequency, Unit> {
    SettingsScreenKt$SharedSettingsScreen$3$2$3$2$1(SettingsViewModel settingsViewModel) {
        super(1, settingsViewModel, SettingsViewModel.class, "setEpisodeAdFrequency", "setEpisodeAdFrequency(Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;)V", 0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        EpisodeAdFrequency episodeAdFrequency = (EpisodeAdFrequency) p1;
        Intrinsics.checkNotNullParameter(episodeAdFrequency, "p0");
        SettingsViewModel settingsViewModel = (SettingsViewModel) ((CallableReference) this).receiver;
        Intrinsics.checkNotNullParameter(episodeAdFrequency, "frequency");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(settingsViewModel), (CoroutineContext) null, (CoroutineStart) null, settingsViewModel.new C04661(episodeAdFrequency, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private void invoke(EpisodeAdFrequency p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        SettingsViewModel settingsViewModel = (SettingsViewModel) ((CallableReference) this).receiver;
        Intrinsics.checkNotNullParameter(p0, "frequency");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(settingsViewModel), (CoroutineContext) null, (CoroutineStart) null, settingsViewModel.new C04661(p0, null), 3, (Object) null);
    }
}
