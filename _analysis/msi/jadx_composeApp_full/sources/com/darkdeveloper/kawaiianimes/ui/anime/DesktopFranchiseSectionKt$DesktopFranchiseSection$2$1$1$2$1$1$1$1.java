package com.darkdeveloper.kawaiianimes.ui.anime;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopFranchiseSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$1$1 implements Function1<Anime, Unit> {
    private /* synthetic */ Function1<Integer, Unit> $onFocusIndex;
    private /* synthetic */ int $index;
    private /* synthetic */ Function1<Anime, Unit> $onClick;

    /* JADX WARN: Multi-variable type inference failed */
    DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$1$1(Function1<? super Integer, Unit> function1, int $index, Function1<? super Anime, Unit> function2) {
        this.$onFocusIndex = function1;
        this.$index = $index;
        this.$onClick = function2;
    }

    private void invoke(Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this.$onFocusIndex.invoke(Integer.valueOf(this.$index));
        this.$onClick.invoke(it);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        Anime anime = (Anime) p1;
        Intrinsics.checkNotNullParameter(anime, "it");
        this.$onFocusIndex.invoke(Integer.valueOf(this.$index));
        this.$onClick.invoke(anime);
        return Unit.INSTANCE;
    }
}
