package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopEpisodeSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopEpisodeSectionKt$SectionHeader$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopEpisodeSectionKt$SectionHeader$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    DesktopEpisodeSectionKt$SectionHeader$1$1$1(EpisodeBrowserState episodeBrowserState) {
        super(0, episodeBrowserState, EpisodeBrowserState.class, "toggleOrder", "toggleOrder()V", 0);
    }

    private void invoke() {
        ((EpisodeBrowserState) ((CallableReference) this).receiver).toggleOrder();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m785invoke() {
        ((EpisodeBrowserState) ((CallableReference) this).receiver).toggleOrder();
        return Unit.INSTANCE;
    }
}
